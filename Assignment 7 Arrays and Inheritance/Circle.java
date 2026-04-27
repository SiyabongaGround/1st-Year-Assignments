/**A program implementing the circle shape
*
*Siyabonga Ground 
*
*23 September 2024
*/

public class Circle extends Shape{
   private double radius;
   
   //copy constructor of the circle class.
   public Circle(Circle circle){
      super(circle);//calls the copy constructor of the Shape class
      this.radius = circle.radius;
   
   }
   
   //Circle constructor
   public Circle(String name, String colour, double radius){
      super(name, colour);
      this.radius = radius;
   }
   
   //returns a string representation
   public String toString(){
      return super.toString()+" Radius "+ this.radius;
   
   }




}