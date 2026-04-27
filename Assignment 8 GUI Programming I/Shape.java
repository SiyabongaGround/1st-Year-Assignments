/**A program implementing the super Class Shape
*
*Siyabonga Ground
*
*29 September 2024
*/

abstract class Shape{
   private String colour;
   private boolean filled;
   
   /**A no argument constructor
   */
   public Shape(){
   }
   
   /**A constructor of the shape class
   */
   public Shape(String color, boolean Filled){
      this.colour = color;
      this.filled = Filled;
   }
   
   /**A get method returning the colour of the shape
   */
   protected String getColor(){
      return this.colour;
   }
   
   /**A setter method setting the colour of the method to the users preferred color
   */
   protected void setColor(String other){
      this.colour = other;
   }

   /**A method that returns true if the colour is filled
   */
   protected boolean isFilled(){
      if(!(this.filled)){
         return false;
      }
      return true;
   }
   
   /**A method that sets the fill of the object
   */
   protected void setFilled(boolean Filled){
      this.filled = Filled;
   }

   /**A method that returns the area of the shape
   */
   public abstract double getArea();
   
   /**A method that returns the perimeter of the shape
   */
   public abstract double getPerimeter();
   
   /**An equals method
   */
   protected boolean equals(Shape other){
      if(!(getClass() != other.getClass())){
         return false;
      }
      return (this.filled == other.filled && this.colour.equals(other.colour));
   
   }
   
   /*toString method
   */
   public String toString(){
      return getClass().getName()+" "+this.colour;
   
   }
   
}