//Program that tests the time and duration classes
//Siyabonga Ground
//12 August 2024

import org.junit.Assert;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TestOfTime{
   @Before 
   public void setUp() {
      // Any setup code needed before tests
   }
   @Test 
   public void Test_1(){
      //Assert.assertEquals(22, b); Use Assert.assertEquals to compare expected and actual values
      Time time = new Time("14:30");
      
      String expectedValue = time.toString();
      String correctValue = "14:30:00";
      
      Assert.assertEquals(expectedValue,correctValue);
   
   }
   
   @Test
   public void Test_2(){
      Time time1 = new Time("15:35:16");
      Time time2 = new Time("13:30:32");
      
      Duration duration = time1.subtract(time2);
      String result = Duration.format(duration, "hour", "minute", "second");
      
      Assert.assertEquals(result,"2 hours 4 minutes 44 seconds");  
   }  
   @Test
   public void Test_3(){
      Time time1 = new Time("15:35:16");
      Time time2 = new Time("15:35:16");
      
      Duration duration = time1.subtract(time2);
      String result = Duration.format(duration, "hour", "minute", "second");
      
      Assert.assertEquals(result,"0 seconds");  
   }  
   @Test
   public void Test_4(){
      Time time = new Time("1:39:42:123");
      
      Duration miliseconds = time.asDuration();
      
      long result = miliseconds.intValue("millisecond");
     
      Assert.assertEquals(result,5982000);
   
   }
   @Test
   public void Test_5(){
      Time time = new Time("1:39:42:123");
      
      Duration miliseconds = time.asDuration();
      
      long result = miliseconds.intValue("seconds");
     
      Assert.assertEquals(result,5982);

   }
   @Test
   public void Test_6(){
      Time time = new Time("1:39:42:123");
      
      Duration miliseconds = time.asDuration();
      
      long result = miliseconds.intValue("minute");
     
      Assert.assertEquals(result,99);
   }
   @Test
   public void Test_7(){
      Time time = new Time("1:39:42:123");
      
      Duration miliseconds = time.asDuration();
      
      long result = miliseconds.intValue("hour");
     
      Assert.assertEquals(result,1);
   }
}
