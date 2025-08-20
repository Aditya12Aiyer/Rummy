import java.util.*;

class Main {
  public static void sort(ArrayList<Card> elements) // sorting method
   {
     String[] numbersL = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
     String[] suitsL = {"Hearts", "Clubs", "Diamonds", "Spades"};
     ArrayList<String> numbers = new ArrayList<String>();
     ArrayList<String> suits = new ArrayList<String>();
     for (int i = 0; i < numbersL.length; i++)
       {
         numbers.add(numbersL[i]);
       }
     for (int i = 0; i < suitsL.length; i++)
       {
         suits.add(suitsL[i]);
       }
      for (int j = 0; j < elements.size() - 1; j++)
        {
          for (int k = j+1; k < elements.size(); k++)
            {
              if (suits.indexOf((elements.get(j)).getCardSuit()) > suits.indexOf((elements.get(k)).getCardSuit()))
                {
                  Card temp = elements.get(j);
                  elements.set(j, elements.get(k));
                  elements.set(k, temp);
                }
              if ((elements.get(j).getCardSuit()).equals((elements.get(k).getCardSuit())))
              {
                if (numbers.indexOf((elements.get(j)).getCardNumber()) > numbers.indexOf((elements.get(k)).getCardNumber()))
                {
                  Card temp = elements.get(j);
                  elements.set(j, elements.get(k));
                  elements.set(k, temp);
                }
              }
            }
        }
   }
  public static void printDeck(ArrayList<Card> elements) // printing method
  {
    sort(elements);
     // printing out the player deck
    int number = 1;
    for (int i = 0; i < elements.size(); i++)
    {
      System.out.print(number + ". " + (elements.get(i)).getCardNumber() + " of " + (elements.get(i)).getCardSuit()); 
      number++;
      System.out.println();
    }
    System.out.println();
  }

  public static boolean check(ArrayList<Card> elements, int a, int b, int c, int d) // Making sure the player's cards can win
  {
    int num = a;
    int[] nums = {a, b, c, d};
    int index = 0; 
      for (int i = 0; i < elements.size(); i++)
        {
          num = nums[index];
          String suit = elements.get(i).getCardSuit();
          for (int j = i+1; j < i+num; j++)
            {
              if (!(suit.equals(elements.get(j).getCardSuit()) && ((elements.get(j-1).getIntCardNumber() == elements.get(j).getIntCardNumber()-1) || ((elements.get(j).getIntCardNumber() == 11 || elements.get(j).getIntCardNumber() == 12) && elements.get(i).getIntCardNumber() == 1)))) // conditions for a valid win
              {
                return false;
              }
            }
          i+=num-1;
          index++;


        }
    return true;
  }

  public static void main(String[] args) {


    ArrayList<Card> cardList = new ArrayList<Card>(); // creating a deck of cards and adding cards to the deck
    String[] numbers = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
    String[] suits = {"Hearts", "Clubs", "Diamonds", "Spades"};
    for (int i = 0; i < 4; i++)
      {
        for (int j = 0; j < 13; j++)
          {
            cardList.add(new Card(numbers[j], suits[i]));
          }
      }

    /*for (int i = 0; i < cardList.size(); i++) // printing out the deck of cards
    {
      System.out.print((cardList.get(i)).getCardNumber()); 
      System.out.print((cardList.get(i)).getCardSuit());
      System.out.println();
    }*/

    ArrayList<Card> playerDeck = new ArrayList<Card>(); // creating a player deck
    ArrayList<Card> player2Deck = new ArrayList<Card>(); // creating a player2 deck
    int r = 0;
    int n = 52;
    for (int i = 0; i < 13; i++) // adding cards to the player deck
    {
      r = (int)(Math.random()*n);
      playerDeck.add(cardList.remove(r));
      n--;
    }
    for (int i = 0; i < 13; i++) // adding cards to the computer deck
    {
      r = (int)(Math.random()*n);
      player2Deck.add(cardList.remove(r));
      n--;
    }


    /*for (int i = 0; i < computerDeck.size(); i++) // printing out the computer's deck of cards
    {
      System.out.print((computerDeck.get(i)).getCardNumber()); 
      System.out.print((computerDeck.get(i)).getCardSuit());
      System.out.println();
    }*/
    Scanner stringScanner = new Scanner(System.in);
    Scanner intDoublescan = new Scanner(System.in);
    /*System.out.println("Would you like to print your deck? If yes, player2 look away! (y/n):");
    System.out.print(">> ");
    String chosenName = stringScanner.nextLine();
    if (chosenName.equals("y"))
    {
      System.out.println("Player Deck:"); // printing out the player deck
      printDeck(playerDeck);
      System.out.println();
    }*/

    System.out.println("Rules: \n");
    System.out.println("The objective is to put your hand in a valid sequence. \n");
    System.out.println("A valid hand consists of 13 cards. 4 groups of cards need to be formed, with 3 groups having 3 cards and the fourth group having 4 cards. \n");
    System.out.println("The groups can be in any order, but group must have cards with consecutive numbers and the same suit. (Ex. Ace of Hearts, 2 of Hearts, 3 of Hearts, 4 of Hearts) \n");
    System.out.println("An Ace can follow a King. (Ex. Ace of Hearts, Jack of Hearts, Queen of Hearts, King of Hearts) \n");
    System.out.println("On the first turn, player 1 must draw from the deck. Player 1 then needs to choose a card to swap, or put down the card they picked up. When a card is put down, it goes in the pile. \n");
    System.out.println("After this, players can draw from the deck or the pile. \n");
    System.out.println("If the player has not completed all 4 groups, they place the card face up. If they have won, they place the card face down. \n");
    System.out.println("The game will now begin. Player 2, look away! \n");
    System.out.println();

    // Main rounds code
    Card topCard = new Card();
    boolean game = true; // represents if the game is still going
    boolean newRound = true; // if the round itself is active
    String drawArea = ""; // if the player is drawing from the pile or deck
    boolean remove = false; // when the player is removing a card from their deck
    boolean playerTurn = true; // if it is player 1's turn
    boolean player2Turn = false; // if it is player 2's turn
    String winner = ""; // the winner of the game
    while (game) // while the game is still going
    {
      while (newRound) // if the round is active
      {
        while (playerTurn) // PLAYER 1'S TURN : ALL CODE REFERS TO PLAYER 1
        {
          printDeck(playerDeck);
          System.out.println("Player 1's turn. Player 2 look away!");
          System.out.println("Would you like to draw a card from deck or pile? (d/p)");
          if (!topCard.getCardNumber().equals("Empty"))
            System.out.println("The top card is " + topCard.getCardNumber() + " of " + topCard.getCardSuit());
          System.out.print(">> ");
          drawArea = stringScanner.nextLine();
          newRound = false;
          if (!(drawArea.equals("p") || drawArea.equals("d"))) // so the player types in either p or d and not an invalid option
          {
            System.out.println("Invalid input. Please try again.");
            System.out.println();
            newRound = true;
          }
          if (drawArea.equals("p") && (topCard.getCardNumber()).equals("Empty")) // making sure player does not draw from empty pile
          {
            System.out.println("You cannot draw from the pile yet. Please draw from deck.");
            newRound = true;
          }

          if (drawArea.equals("d")) // what to do if player draws from deck
          {
            Card chosenCard = cardList.remove((int)(Math.random()*cardList.size())); // drawing a random card from the deck

            System.out.println("You drew " + chosenCard.getCardNumber() + " of " + chosenCard.getCardSuit());
            playerDeck.add(chosenCard); // adding the card to the player deck
            System.out.println();
            System.out.println("Player 1's Deck:"); // printing out the player deck
            printDeck(playerDeck);
            System.out.println();
            remove = true;
          }

          if (drawArea.equals("p") && !(topCard.getCardNumber()).equals("Empty")) // what to do if player draws from pile
          {
            Card chosenCard = topCard; // drawing the top card of the pile

            System.out.println("You drew " + chosenCard.getCardNumber() + " of " + chosenCard.getCardSuit());
            playerDeck.add(chosenCard); // adding the card to the player deck
            System.out.println();
            System.out.println("Player 1's Deck:"); // printing out the player deck

            printDeck(playerDeck);
            System.out.println();
            remove = true;
          }

          if (remove)
          {
            System.out.println("Choose a card to remove by entering the position of the card (1-14)"); // asking player to remove a card and place in the pile
            System.out.println(">> ");
            topCard = playerDeck.remove(intDoublescan.nextInt()-1); // asssigning the top card of the pile as the card that has been removed
            System.out.println("You placed " + topCard.getCardNumber() + " of " + topCard.getCardSuit());
            System.out.println();
            System.out.println("Would you like to place this card face up or down (up/down)?");
            System.out.println(">> ");
            remove = false;
            if (stringScanner.nextLine().equals("up")) // if player placed the card faced up or down
            {
              for (int i = 1; i <= 50; i++)
                System.out.println();
              newRound = true;
              playerTurn = false;
              player2Turn = true;
            }
            else
            {
              winner = "Player 1";
              newRound = false;
              playerTurn = false;
            }  
          }
        }

          while (player2Turn) // PLAYER 2'S TURN : ALL CODE REFERS TO PLAYER 2
          {
            printDeck(player2Deck);
            System.out.println("Player 2's turn");
            System.out.println("Would you like to draw a card from deck or pile? (d/p)");
            System.out.println("The top card is " + topCard.getCardNumber() + " of " + topCard.getCardSuit());
            System.out.print(">> ");
            drawArea = stringScanner.nextLine();
            newRound = false;
            if (!(drawArea.equals("p") || drawArea.equals("d"))) // so the player types in either p or d and not an invalid option
            {
              System.out.println("Invalid input. Please try again.");
              System.out.println();
              newRound = true;
            }

            if (drawArea.equals("p") && (topCard.getCardNumber()).equals("Empty")) // making sure player does not draw from empty pile
            {
              System.out.println("You cannot draw from the pile yet. Please draw from deck.");
              newRound = true;
            }

            if (drawArea.equals("d")) // what to do if player draws from deck
            {
              Card chosenCard = cardList.remove((int)(Math.random()*cardList.size())); // drawing a random card from the deck
              System.out.println();
              System.out.println("You drew " + chosenCard.getCardNumber() + " of " + chosenCard.getCardSuit());
              player2Deck.add(chosenCard); // adding the card to the player deck
              System.out.println();
              System.out.println("Player 2's Deck:"); // printing out the player deck
              printDeck(player2Deck);
              remove = true;
            }

            if (drawArea.equals("p") && !(topCard.getCardNumber()).equals("Empty")) // what to do if player draws from pile
            {
              Card chosenCard = topCard; // drawing the top card of the pile
              System.out.println();    
              System.out.println("You drew " + chosenCard.getCardNumber() + " of " + chosenCard.getCardSuit());
              player2Deck.add(chosenCard); // adding the card to the player deck

              System.out.println();
              System.out.println("Player 2's Deck:"); // printing out the player deck

              printDeck(player2Deck);
              remove = true;
            }

            if (remove)
            {
              System.out.println("Choose a card to remove by entering the position of the card (1-14)"); // asking player to remove a card and place in the pile
              System.out.println(">> ");
              topCard = player2Deck.remove(intDoublescan.nextInt()-1); // asssigning the top card of the pile as the card that has been removed
              System.out.println("You placed " + topCard.getCardNumber() + " of " + topCard.getCardSuit());
              System.out.println();
              System.out.println("Would you like to place this card face up or down (up/down)?");
              System.out.println(">> ");
              remove = false;
              if (stringScanner.nextLine().equals("up")) // if player placed the card faced up or down
              {
                for (int i = 1; i <= 50; i++)
                  System.out.println();
                newRound = true;
                playerTurn = true;
                player2Turn = false;
              }
              else
              {
                winner = "Player 2";
                newRound = false;
                playerTurn = false;
                player2Turn = false;
              }
            }
          }

      }

      // if the player declares the round finished
      System.out.println();
      System.out.println(winner + "'s Deck:"); // printing out the player deck

      if (winner.equals("Player 1"))
        printDeck(playerDeck);
      if (winner.equals("Player 2"))
        printDeck(playerDeck);

      boolean correct = false;
      System.out.println("How would you like to group your deck? (a, b, c, d)"); // checking to see how the player has organized the deck
      System.out.println("a. 4, 3, 3, 3");
      System.out.println("b. 3, 4, 3, 3");
      System.out.println("c. 3, 3, 4, 3");
      System.out.println("d. 3, 3, 3, 4");
      System.out.println(">> ");
      String group = stringScanner.nextLine();
      if (group.equals("a")) // if they choose the order 4, 3, 3, 3
      {
        if (winner.equals("Player 1"))
        {
          correct = check(playerDeck, 4, 3, 3, 3); // checks if the player's deck is valid
          if (correct)
          {
            System.out.println("Congratulations! " + winner + " has won the game!");
            game = false;
          }
          else
          {
            for (int i = 1; i <= 50; i++)
              System.out.println();
            System.out.println("Not valid for a win. The game continues.");
            playerTurn = false;
            player2Turn = true;
            newRound = true;

          }
        }
        if (winner.equals("Player 2"))
          {
            correct = check(player2Deck, 4, 3, 3, 3);
            if (correct)
            {
              System.out.println("Congratulations! " + winner + " has won the game!");
              game = false;
            }
            else
            {
              for (int i = 1; i <= 50; i++)
                System.out.println();
              System.out.println("Not valid for a win. The game continues.");
              playerTurn = true;
              player2Turn = false;
              newRound = true;
            }
          }
      }
      if (group.equals("b")) // if they choose the order 4, 3, 3, 3
      {
        if (winner.equals("Player 1"))
        {
          correct = check(playerDeck, 3, 4, 3, 3); // checks if the player's deck is valid
          if (correct)
          {
            System.out.println("Congratulations! " + winner + " has won the game!");
            game = false;
          }
          else
          {
            for (int i = 1; i <= 50; i++)
              System.out.println();
            System.out.println("Not valid for a win. The game continues.");
            playerTurn = false;
            player2Turn = true;
            newRound = true;
          }
        }
        if (winner.equals("Player 2"))
          {
            if (correct)
            {
              System.out.println("Congratulations! " + winner + " has won the game!");
              game = false;
            }
            else
            {
              for (int i = 1; i <= 50; i++)
                System.out.println();
              System.out.println("Not valid for a win. The game continues.");
              playerTurn = true;
              player2Turn = false;
              newRound = true;
            }
          }
      }
      if (group.equals("c")) // if they choose the order 4, 3, 3, 3
      {
        if (winner.equals("Player 1"))
        {
          correct = check(playerDeck, 3, 3, 4, 3); // checks if the player's deck is valid
          if (correct)
          {
            System.out.println("Congratulations! " + winner + " has won the game!");
            game = false;
          }
          else
          {
            for (int i = 1; i <= 50; i++)
              System.out.println();
            System.out.println("Not valid for a win. The game continues.");
            playerTurn = false;
            player2Turn = true;
            newRound = true;
          }
        }
        if (winner.equals("Player 2"))
          {
            correct = check(player2Deck, 3, 3, 4, 3);
            if (correct)
            {
              System.out.println("Congratulations! " + winner + " has won the game!");
              game = false;
            }
            else
            {
              for (int i = 1; i <= 50; i++)
                System.out.println();
              System.out.println("Not valid for a win. The game continues.");
              playerTurn = true;
              player2Turn = false;
              newRound = true;
            }
          }
      }
      if (group.equals("d")) // if they choose the order 4, 3, 3, 3
      {
        if (winner.equals("Player 1"))
        {
          correct = check(playerDeck, 3, 3, 3, 4); // checks if the player's deck is valid
          if (correct)
          {
            System.out.println("Congratulations! " + winner + " has won the game!");
            game = false;
          }
          else
          {
            for (int i = 1; i <= 50; i++)
              System.out.println();
            System.out.println("Not valid for a win. The game continues.");
            playerTurn = false;
            player2Turn = true;
            newRound = true;
          }
        }
        if (winner.equals("Player 2"))
          {
            correct = check(player2Deck, 3, 3, 3, 4);
            if (correct)
            {
              System.out.println("Congratulations! " + winner + " has won the game!");
              game = false;
            }
            else
            {
              for (int i = 1; i <= 50; i++)
                System.out.println();
              System.out.println("Not valid for a win. The game continues.");
              playerTurn = true;
              player2Turn = false;
              newRound = true;
            }
          }
      }



    }







  }
}