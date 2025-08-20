public class Card
{
  private String cardNumber;
  private String cardSuit;
  private int intCardNumber;

  public Card()
  {
    cardNumber = "Empty";
    cardSuit = "Empty";
  }

  public Card(String number, String suit)
  {
    cardNumber = number;
    cardSuit = suit;
    if (number.equals("Ace"))
      intCardNumber = 1;
    else if (number.equals("Jack"))
      intCardNumber = 11;
    else if (number.equals("Queen"))
      intCardNumber = 12;
    else if (number.equals("King"))
      intCardNumber = 13;
    else
    {
      intCardNumber = Integer.valueOf(number);
    }
  }

  public String getCardNumber()
  {
    return cardNumber;
  }

  public String getCardSuit()
  {
    return cardSuit;
  }

  public void setIntCardNumber(String number)
  {
    intCardNumber = Integer.valueOf(number);
  }

  public int getIntCardNumber()
  {
    return intCardNumber;
  }

}