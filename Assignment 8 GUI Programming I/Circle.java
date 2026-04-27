/**A program implementing the Circle class
*
*Siyabonga Ground
*
*29 September 2024
*/

public class Circle extends Shape{
   private double radius;
   
   /**A no arguemnt constructor
   */
   public Circle(){
   }

   /**A circle constructor that only takes in a single argument
   */
   public Circle(double r){
      this.radius = r;
   }
   
   /**A constructor of the circle class
   */
   public Circle(double Radius, String colour, boolean filled){
      super(colour, filled);
      this.radius = Radius;
   }
   
   /**A method to get the radius of the circle
   */
   public double getRadius(){
      return this.radius;
   }
   
   /**A method that sets the radius
   */
   public void setRadius(double Radius){
      this.radius = Radius;
   }
   
   /**A method to get the Area of the Circle
   */
   public double getArea(){
      return (Math.PI*(this.radius*this.radius));
   }
   
   /**A method that gets the perimeter of the cirle
   */
   public double getPerimeter(){
      return (2*Math.PI*this.radius);
   }
   
   /*Method that checks if object is a circle object
   */
   public boolean equals(Circle circle){
      if(this.getClass() != circle.getClass()){
         return false;
      }else{
         return (getRadius() == circle.getRadius());
      }
   
   }
   
   /*toString method
   */
   public String toString(){
      return super.toString()+" Radius "+this.radius;
   }




}