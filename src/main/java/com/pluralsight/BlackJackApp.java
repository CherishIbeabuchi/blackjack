package com.pluralsight;
import java.util.Scanner;


public class BlackJackApp {
    public static final String RESET = "\u001B[0m";
    public static final String DIAMONDS = "\u2666";
    public static final String BRIGHT_BLUE = "\u001B[94m";


    public static void main(String[] args) {

        //? header
        System.out.println(
                "██████╗ ██╗      █████╗  ██████╗██╗  ██╗     ██╗ █████╗  ██████╗██╗  ██╗");
        System.out.println(
                "██╔══██╗██║     ██╔══██╗██╔════╝██║ ██╔╝     ██║██╔══██╗██╔════╝██║ ██╔╝");
        System.out.println(
                "██████╔╝██║     ███████║██║     █████╔╝      ██║███████║██║     █████╔╝");
        System.out.println(
                "██╔══██╗██║     ██╔══██║██║     ██╔═██╗ ██   ██║██╔══██║██║     ██╔═██╗");
        System.out.println(
                "██████╔╝███████╗██║  ██║╚██████╗██║  ██╗╚█████╔╝██║  ██║╚██████╗██║  ██╗");
        System.out.println(
                "╚═════╝ ╚══════╝╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝ ╚════╝ ╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝" );


        System.out.println();
        Scanner cScans = new Scanner(System.in);

        //get my player's input
        System.out.print( DIAMONDS + BRIGHT_BLUE + " Enter player 1 name " + RESET + DIAMONDS + RESET + ": " );
        String somePlayer1Name = cScans.nextLine();

        System.out.print( DIAMONDS + BRIGHT_BLUE + " Enter player 2 name "+ RESET +  DIAMONDS + RESET + ": ");
        String somePlayer2Name = cScans.nextLine();

        // Create player objects
        Player player1 = new Player(somePlayer1Name);
        Player player2 = new Player(somePlayer2Name);

        //> Create the deck and shuffle
        Deck theDeck = new Deck();
        theDeck.shuffle();

        System.out.println();

        //? Ask how many cards
        System.out.print(DIAMONDS + BRIGHT_BLUE + " How many cards should each player receive? " + RESET + DIAMONDS + RESET + " : ");
        int numberOfCards = cScans.nextInt();


        //?Deal 2 cards to each player
        for (int i = 0; i < numberOfCards; i++) {

            player1.getHand().deal(theDeck.deal());
            player2.getHand().deal(theDeck.deal());

        }
        //? Display Player 1 Hand
        System.out.println();
        System.out.println(player1.getName() + "'s Hand: ");
        for (Card card : player1.getHand().getCards()) {
            card.flip();
            System.out.println(card.getValue() + " of " + card.getSuit());

        }

        //? Display Player 2 Hand
        System.out.println();
        System.out.println(player2.getName() + "'s Hand:");

        for (Card card : player2.getHand().getCards()) {

            card.flip();
            System.out.println(card.getValue() + " of " + card.getSuit());
        }

         //* Calculate Scores
         int thePlayer1Total = player1.getHand().getValue();
         int thePlayer2Total = player2.getHand().getValue();

         //? Display scores

        System.out.println();
        System.out.println(player1.getName() + "'s score: " + thePlayer1Total);

        System.out.println(player2.getName() + "'s score: " + thePlayer2Total);

        //! Determine the winner
        if (thePlayer1Total > 21 && thePlayer2Total > 21 ) {
            System.out.println("No winner. Both players busted!");

        }
        else if (thePlayer1Total > 21 ) {
            System.out.println(player2.getName() + "wins!");
        }
        else if (thePlayer2Total > 21) {
            System.out.println(player1.getName() + "wins!");
        }
        else if (thePlayer1Total > thePlayer2Total) {
            System.out.println(player1.getName() + " wins!");
        }
        else if (thePlayer2Total > thePlayer1Total) {
            System.out.println(player2.getName() + " wins!");
        }
        else {
            System.out.println("It's a tie! ");
        }

        //? Close my scanner
        cScans.close();
        }


    }

