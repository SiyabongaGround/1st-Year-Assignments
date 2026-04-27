//Program showing a Ticket class of object
//Siyabonga Ground
//12 August 2024


public class Ticket{
   public String id;
   public Time issueTime;
   
   public Ticket(Time currentTime, String id) {
        this.issueTime = currentTime;  //assign the issue time
        this.id = id;  //assign the unique id
   }
   
   public String ID(){
      return id;   
   }
   public Duration age(Time currentTime){
      return currentTime.subtract(issueTime);
   }
   
   public String toString() {
      return "Ticket[id=" + id + ", time=" + issueTime.toString() + "]";
   }

}