/**A program implementing a simple game called Cows and Bulls
*
*Siyabonga Ground
*
*22 September 2024
*/

import java.util.Scanner;

public class CowsAndBulls{
   public final static int NUM_DIGITS = 4;
   public final static int MAX_VALUE = 9876;
   public final static int MIN_VALUE = 1234;
   public final static int MAX_GUESSES = 10;
   public int guesses;
   public int mysteryNumber;
   public boolean guessed;
   
   /** A CowsAndBulls game using the given randomisation seed value to generate a mystery number of 
       NUM_DIGITS length, and that gives the player MAX_GUESSES guesses
   */
   public CowsAndBulls(int seed){
      NumberPicker randomNumber = new NumberPicker(seed, 1, 9);
      this.guesses = MAX_GUESSES;
      this.guessed = false;
      
      int index;
      for(index=0; index<4; index++){
         if(randomNumber.hasNext()){
            this.mysteryNumber = this.mysteryNumber * 10 + randomNumber.nextInt();
         }
      }
   }
   
   //Obtaining the number of Guesses remaining
   public int guessesRemaining(){
      return this.guesses;  
   }
   
   //Evaluating that the guess and mystery number are equal returning the outcome
   public Result guess(int guessNumber){
      int matches = NumberUtils.countMatches(guessNumber, mysteryNumber);
      int intersect = NumberUtils.countIntersect(guessNumber, mysteryNumber);
      int bulls = 0;
      int cows = 0;
      
      if(matches == 4){
         this.guessed = true;
         this.guesses = this.guesses - 1;
         bulls = matches;
         cows = 0;
         
      }else{
         this.guesses = this.guesses - 1;
         bulls = matches;
         if(intersect>=1){
            cows = intersect - matches;
         }
      }
      return new Result(cows, bulls); //Returning a result object with the obtain number of cows and bulls.
   }
   
   //forfeiting the game and returning the mystery number.
   public int giveUp(){
      this.guessed = true;
      return mysteryNumber;
   }
   
   //checking if the game is over
   public boolean gameOver(){
      return guessesRemaining() == 0 || this.guessed;
   }
   
}