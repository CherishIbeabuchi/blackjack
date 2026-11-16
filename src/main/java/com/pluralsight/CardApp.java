package com.pluralsight;

public class CardApp {

    public static void main(String[] args) {

        //create the deck
        Deck deck = new Deck();

        System.out.println("Deck Size: " + deck.getSize());

        //t
        deck.shuffle();

        Card theCard = deck.deal();

        //flip the card over
        theCard.flip();

        //print info about the card
        System.out.println("Card Value: " + theCard.getValue());
        System.out.println("Card Suit: " + theCard.getSuit());

        // flip the card back
        theCard.flip();

        //create the hand
        Hand hand1 = new Hand();

        // deal 5 cards from the deck and add them to the hand
        for (int i = 0; i < 5; i++) {
            // get a card from the deck
            Card card = deck.deal();
            // deal that card to the hand
            hand1.deal(card);
        }

        //print out the value of all the cards in the hand
        System.out.println("This hand is worth " + hand1.getValue());
    }

}