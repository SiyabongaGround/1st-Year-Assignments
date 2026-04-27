//A program implementing the Employee class
//Siyabonga Ground
//15 September 2024

import java.util.ArrayList;
import java.util.List;

public class Employee{

   private CalendarTime signIn;
   private String Name;
   private String ID;
   private List<Shift> shift;
   
   //constructor for the employee class
   public Employee(String name, String uid){
      this.Name = name;
      this.ID = uid;
      this.shift = new ArrayList<>();
      this.signIn = null;
   }
   
   //Obtaining the number of hours the employee worked the whole week
   public Duration hours(Week w){
      List<Shift> results = get(w);
      Duration totalDuration = new Duration(0);
      for(Shift shift: results){
         totalDuration = totalDuration.add(shift.length());
      }
      return totalDuration;
   }
   
   //checking if the employee is present
   public boolean present(){
      if(signIn==null){
         return false;
      }else{
         return true;
      }
   }
   
   //checking if the employee was present during a particular date
   public boolean present(Date d){
      boolean isPresent = false;
      if(signIn!=null && signIn.date().equals(d)){
         isPresent = true;
         return isPresent;
      }else{
         return false;
      }
   
   }
   
   //checking if the employee worked on a partivular date
   public boolean worked(Date d){
      boolean worked = false;
      for(Shift shift: shift){
         if(shift.includesDate(d)){
            worked = true;
            return worked;
         }
      }
      return worked;
   
   }
   
   //checking if an employee worked during that week
   public boolean worked(Week w){
      boolean worked = false;
      for(Shift shift: shift){
         if(shift.inWeek(w)){
            worked = true;
            return worked;
         }
      }
      return worked;   
   }
   
   //obtain employee id
   public String UID(){
      return this.ID;
   }
   
   //obtain employee name
   public String name(){
      return this.Name;
   
   }
   
   //obtaining a list of the shifts worked by the employee a particular date
   public List<Shift> get(Date d){
      List<Shift> results = new ArrayList<>();
      for(Shift shift: shift){
         if(shift.includesDate(d)){
            results.add(shift);
         }
      }
      return results;
   }
   
   //obtaining a list of the shifts worked by the employee a particular week
   public List<Shift> get(Week w){
      List<Shift> results = new ArrayList<>();
      for(Shift shift: shift){
         if(shift.inWeek(w)){
            results.add(shift);
         }
      }
      return results;
   }

   //signing in the employee
   public void signIn(Date d, Time t){
      signIn = new CalendarTime(d, t);
      return;
   }
   
   //signing out the employee
   public void signOut(Date d,Time t){
        CalendarTime signOut = new CalendarTime(d, t);
        if(signOut.compareTo(signIn)>0){
            Shift shifts = new Shift(signIn, signOut);
            shift.add(shifts);
            signIn = null;
        }
   }
   
}