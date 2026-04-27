/**A program implementing inheritance
*
*Siyabonga Ground
*
*23 September 2024
*/

public class Shape{
   private String Name;
   private String Colour;
   
   //Copy constructor of the shape class
   public Shape(Shape shapeName){
      this.Name = shapeName.Name;
      this.Colour = shapeName.Colour;
   
   }
   
   //Shape constructor taking in a string as name and colour
   public Shape(String name, String colour){
      this.Name = name;
      this.Colour = colour;
   
   }
   
   //returns a string representation
   public String toString(){
      return this.Name +" "+this.Colour;
   
   }


}