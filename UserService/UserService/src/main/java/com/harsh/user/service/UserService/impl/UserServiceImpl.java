package com.harsh.user.service.UserService.impl;

import com.harsh.user.service.UserService.entities.Hotel;
import com.harsh.user.service.UserService.entities.Rating;
import com.harsh.user.service.UserService.entities.User;
import com.harsh.user.service.UserService.exception.ResourceNotFoundException;
import com.harsh.user.service.UserService.external.services.HotelService;
import com.harsh.user.service.UserService.repositories.UserRepository;
import com.harsh.user.service.UserService.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User saveUser(User user){
        System.out.println("Name = " + user.getName());
        System.out.println("Email = " + user.getEmail());
        System.out.println("About = " + user.getAbout());
        // generate unique user id
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    //get all user
    @Override
    public List<User> getAllUser(){
        //implement RATING SERVICE CALL: USING REST TEMPLATE
        return userRepository.findAll();
    }

    //get single user
    @Override
    public User getUser(String userId){
        //get user from database with help of user repository
        User user =  userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with given id is not found on server !! " + userId));

        //fetch rating of above user from RATING SERVICE
        //http://localhost:8083/ratings/users/89bfc016-0e6c-4a43-87b5-a413e738e458
        Rating[] ratingsOfUser = restTemplate.getForObject("http://RATINGSERVICE/ratings/users/" + user.getUserId(), Rating[].class);
        logger.info("Ratings mili: {}", ratingsOfUser);

        List<Rating> ratings= Arrays.stream(ratingsOfUser).toList();

        List<Rating> ratingList = ratings.stream().map(rating ->{
            //api call to hotel service to get the hotel
            //http://localhost:8082/hotels/ea1c46bb-1b3d-4a08-a387-b03eee52e9c3
            //ResponseEntity<Hotel> forEntity= restTemplate.getForEntity("http://HOTEL SERVICE/hotels/" + rating.getHotelId(), Hotel.class);
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
//            logger.info("response status code: {}",forEntity.getStatusCode());

            //set the hotel rating
            rating.setHotel(hotel);

            //return the rating
            return rating;
        }).collect(Collectors.toList());

        user.setRatings(ratingList);
        return user;
    }
}
