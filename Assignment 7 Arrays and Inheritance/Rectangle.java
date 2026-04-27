/**A program implementing the rectangle shape
*
*Siyabonga Ground
*
*23 September 2024
*/

public class Rectangle extends Shape{
   private double Length;
   private double width;
   
   //Copy constructor of the rectangle class
   public Rectangle(Rectangle rectangle){
      super(rectangle);//this calls the copy constructor of the Shape class.
      this.Length = rectangle.Length;
      this.width = rectangle.width;
   
   }
   
   //Rectangle constructor
   public Rectangle(String name, String colour, double length, double width){
      super(name, colour);
      this.Length = length;
      this.width = width;  
   }
   
   //returns a string representation of the shape.
   public String toString(){
      return super.toString() + " Length "+this.Length+" Width "+this.width; 
   
   
   }






}