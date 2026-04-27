//A program that creates the register for the tickets issued
//Siyabonga Ground
//13 August 2024

public class Register {
   public Ticket[] tickets;
   public int numTickets = 0;
   
   public Register(){
      tickets = new Ticket[100];
   }

   public void add(Ticket ticket){
      if (numTickets < 100) {
         tickets[numTickets] = ticket;  //this adds the ticket to the array at the next available index
         ++numTickets; 
      } else {
         System.out.println("Register is full. Cannot add more tickets.");     
      }
   } 

   public boolean contains(String ticketID){
      for(int i = 0; i < numTickets; ++i){
         if (ticketID.equals(tickets[i].ID())){
            return true;
         }
      }
      return false;  //return false if no match is found after the loop
   }

   public Ticket retrieve(String ticketID){
      for(int i = 0; i < numTickets; ++i){
         if (ticketID.equals(tickets[i].ID())){
            return tickets[i];
         }
      }
      return null;  //returns null if the ticket is not found
   }
}
