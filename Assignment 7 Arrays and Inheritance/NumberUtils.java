/**A program that shows a NumberUtils class declaration that contains a collection 
*of useful routines.
*
*Siyabonga Ground
*
*22 September 2024
*/

public class NumberUtils{

   private NumberUtils(){
   }
   
   //creates an array from a given digit
   public static int[] toArray(int number){
   
      Integer newNumber = number;
      String str = Integer.toString(newNumber);
      
      int[] integerArray = new int[str.length()];
      
      int index;
      for(index = 0; index < str.length(); index++){
         char singleCharacter = str.charAt(index);
         int otherNum = Integer.parseInt(Character.toString(singleCharacter));//converts single character to string then to int.
         
         //adds each number to the array
         integerArray[index] = otherNum;
      
      
      }
      
      return integerArray;
   }
   
   //counts the matches in the two entered digits
   public static int countMatches(int numberA, int numberB){
      int[] arrayOne = toArray(numberA);
      int[] arrayTwo = toArray(numberB);
      int count = 0;
      
      //if statement checks if the two arrays have the same length
      if(arrayOne.length == arrayTwo.length){
         int index;
         for(index = 0; index<arrayOne.length && index<arrayTwo.length; index++){
            if(arrayOne[index] == arrayTwo[index]){
               count += 1;
            }
         }
      }
      return count;  
   }
   
   //counts the number of digits these two numbers have in common.
   public static int countIntersect(int numberA,int numberB){
      int[] arrayA = toArray(numberA);
      int[] arrayB = toArray(numberB);
      int count = 0;
      
      
      int index;
      for(index = 0; index < arrayA.length; index++){//first for loop obtains a digit from the first array
         int num = arrayA[index];
         for(int j = 0; j<arrayB.length; j++){//second for loop check if that digit is equal any digit in the second array, adds one to count if true
            if(num == arrayB[j]){
               count += 1;
            }
         }
      }
      return count;
   }
}




