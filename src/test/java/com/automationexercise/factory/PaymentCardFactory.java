package com.automationexercise.factory;

import com.automationexercise.models.PaymentCard;
import com.automationexercise.models.User;

public class PaymentCardFactory {

    public static PaymentCard createPaymentCard()
    {
        PaymentCard paymentCard =new PaymentCard();

        paymentCard.setNameOnCard("Salah");
        paymentCard.setCardNumber("1234567890123456");

        paymentCard.setCvc("123");

        paymentCard.setExpiryMonth("12");
        paymentCard.setExpiryYear("2028");




        return paymentCard;

    }

}
