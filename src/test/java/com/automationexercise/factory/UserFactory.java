package com.automationexercise.factory;


import com.automationexercise.enums.Gender;
import com.automationexercise.models.User;

public class UserFactory {

    public static User createUser()
    {
        User user = new User();

        user.setName("Salah");

        user.setEmail(
                "salah"
                        + System.currentTimeMillis()
                        + "@gmail.com");

        user.setPassword("123456");

        user.setGender(Gender.MR);

        user.setBirthDay("12");

        user.setBirthMonth("November");

        user.setBirthYear("2000");

        user.setFirstName("Salah");

        user.setLastName("Ebrahim");

        user.setCompany("freelance");

        user.setAddress1("Giza");

        user.setAddress2("Cairo");

        user.setCountry("Singapore");

        user.setState("Giza");

        user.setCity("6 October");

        user.setZipCode("12345");

        user.setMobile("01099649356");

        return user;
    }
}