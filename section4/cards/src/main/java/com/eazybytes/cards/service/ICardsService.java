package com.eazybytes.cards.service;

import com.eazybytes.cards.dto.CardsDto;

public interface ICardsService {

    /**
     *
     * @param mobileNumber - Mobile Number of the Customer
     */
    void createCard(String mobileNumber);

    /**
     *
     * @param mobileNumber - Mobile Number of the Customer
     * @return card detail for this mobile number
     */
    CardsDto fetchCard(String mobileNumber);

    /**
     *
     * @param cardsDto - Cards Detail to update
     * @return boolean indicate whether the card is successfully updated or not
     */
    boolean updateCard(CardsDto cardsDto);

    /**
     *
     * @param mobileNumber - Mobile Number of the Customer
     * @return boolean indicate whether the card is successfully delete or not
     */
    boolean deleteCard(String mobileNumber);
}
