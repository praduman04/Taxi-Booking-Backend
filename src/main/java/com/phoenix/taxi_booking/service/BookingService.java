package com.phoenix.taxi_booking.service;

import com.phoenix.taxi_booking.Exception.CabNotAvailable;
import com.phoenix.taxi_booking.Exception.CustomerNotFound;
import com.phoenix.taxi_booking.dto.Response.BookingResponse;
import com.phoenix.taxi_booking.dto.request.BookingRequest;
import com.phoenix.taxi_booking.models.Booking;
import com.phoenix.taxi_booking.models.Cab;
import com.phoenix.taxi_booking.models.Customer;
import com.phoenix.taxi_booking.models.Driver;
import com.phoenix.taxi_booking.repository.BookingRepo;
import com.phoenix.taxi_booking.repository.CabRepo;
import com.phoenix.taxi_booking.repository.CustomerRepo;
import com.phoenix.taxi_booking.repository.DriverRepo;
import com.phoenix.taxi_booking.transformer.BookingTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingService {
    @Autowired
    CustomerRepo customerRepo;
    @Autowired
    CabRepo cabRepo;
    @Autowired
    DriverRepo driverRepo;
    @Autowired
    JavaMailSender javaMailSender;
    @Autowired
    BookingRepo bookingRepo;
    public BookingResponse bookCab(BookingRequest bookingRequest,int customerId){
        Optional<Customer> customer=customerRepo.findById(customerId);
        if(customer.isEmpty()){
            throw new CustomerNotFound("Invalid customer Id");
        }
        Customer savedCustomer=customer.get();
        Cab availableCab=cabRepo.getCabRandomly();
        if(availableCab==null){
            throw new CabNotAvailable("Cab Not Available");
        }
        Booking booking= BookingTransformer.bookingRequestToBooking(bookingRequest,availableCab.getPerKmRate());
        Booking savedBooking=bookingRepo.save(booking);
        availableCab.setAvailable(false);
        savedCustomer.getBookings().add(savedBooking);
       Optional <Driver> driver=driverRepo.findByCab_CabId(availableCab.getCabId());
        driver.get().getBookings().add(savedBooking);
        Customer customerBooked=customerRepo.save(savedCustomer);
        Driver driverBooked=driverRepo.save(driver.get());
        sendMail(customerBooked);
        return BookingTransformer.bookingToBookingResponse(savedBooking,availableCab,customerBooked,driverBooked);

    }
    private void sendMail(Customer customer){
        String text="Congrate!! "+customer.getName()+". Your cab has been booked.";
        SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
        simpleMailMessage.setFrom("pradumankumar.pk5@gamil.com");
        simpleMailMessage.setTo(customer.getEmailId());
        simpleMailMessage.setSubject("Cab Booked Successfully.");
        simpleMailMessage.setText(text);
        javaMailSender.send(simpleMailMessage);

    }
}
