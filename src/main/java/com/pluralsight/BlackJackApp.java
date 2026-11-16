package com.pluralsight;

import java.awt.*;
import java.util.Scanner;


public class BlackJackApp {
    public static final String SPADES = "\u2660";
    public static final String CLUBS = "\u2663";
    public static final String HEARTS = "\u2665";
    public static final String DIAMONDS = "\u2666";

    // Reset
    public static final String RESET = "\u001B[0m";

    // Bright Colors
    public static final String BRIGHT_BLACK = "\u001B[90m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_BLUE = "\u001B[94m";
    public static final String BRIGHT_PURPLE = "\u001B[95m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static void main(String[] args) {

        //? header

        System.out.println();
        Scanner cScans = new Scanner(System.in);

        //get my player names
        System.out.println( DIAMONDS + BRIGHT_BLUE + " Enter player 1 name" + RESET + ": " + DIAMONDS + RESET );

        String somePlayer1Name = cScans.nextLine();

        System.out.println("Enter player 2 name: ");

        String somePlayer2Name = cScans.nextLine();


        //> Create the deck
        Deck theDeck = new Deck();
        theDeck.shuffle();

        //? Create hands
        Hand myPlayer1hand = new Hand();
        Hand myPlayer2hand = new Hand();

        //?Deal 2 cards to each player
        myPlayer1hand.deal(theDeck.deal());
        myPlayer2hand.deal(theDeck.deal());

        myPlayer1hand.deal(theDeck.deal());
        myPlayer2hand.deal(theDeck.deal());

        //Display the Scores
         int thePlayer1Total = myPlayer1hand.getValue();

         int thePlayer2Total = myPlayer2hand.getValue();

        System.out.println();

        System.out.println(somePlayer1Name + "'s Hand:");


    }
}
