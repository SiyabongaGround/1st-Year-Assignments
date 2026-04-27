//A program implementing the Shift Class
//Siyabonga Ground
//14 Spetember 2024

public class Shift{
   private CalendarTime Begin;
   private CalendarTime End;
   
   //creating a constuctor for teh shift class
   public Shift(CalendarTime start, CalendarTime finish){
      this.Begin = start;
      this.End = finish;
   }
   
   //obtaining the start of the shift
   public CalendarTime start(){
      return Begin;
   }
   
   //Obtaining the end of the shift
   public CalendarTime finish(){
      return End;
   }
   
   //checking to see if the start of particular shift falls within the given week 
   public boolean inWeek(Week w){
      boolean withinShift = false;
      if(w.includes(start().date())){
         withinShift = true;
         return withinShift;
      }
      return withinShift;
   }
   
   public boolean includesDate(Date d){
      int compareStart = Begin.date().compareTo(d);
      int compareEnd = End.date().compareTo(d);
      
      return (compareStart <= 0 && compareEnd>=0);
   }
   
   public Duration length(){
      return End.subtract(Begin);
   
   }
   
   //obtain a string representation of the shift
   public String toString(){
      return Begin.date()+"%"+Begin.time()+" - "+End.date()+"%"+End.time();
   
   }
   
}