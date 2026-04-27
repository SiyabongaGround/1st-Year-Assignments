/**A program implementing the Rectangle class
*
*Siyabonga Ground
*
*29 September 2024
*/

public class Rectangle extends Shape{
   private double width;
   private double height;

   /**No argument constructor
   */
   public Rectangle(){
   }

   /**A constructor taking in  the height and the width
   */
   public Rectangle(double Width, double Height){
      this.width = Width;
      this.height = Height;
   }
   
   /**A constructor taking in all arguments
   */
   public Rectangle( double Width, double Height, String colour, boolean filled){
      super(colour, filled);
      this.width = Width;
      this.height = Height;
   }

   /**A method to get the width
   */
   public double getWidth(){
      return this.width;
   }

   /**Method to set width
   */
   public void setWidth(double Width){
      this.width = Width;
   }
   
   /**A method to get the height
   */
   public double getHeight(){
      return this.height;
   }
   
   /**A method to set the height
   */
   public void setHeight(double Height){
      this.height = Height;
   }
   
   /**A method to return the area
   */
   public double getArea(){
      return (this.width*this.height);
   }

   /**A method to get the perimeter
   */
   public double getPerimeter(){
      return (2*(this.width+this.height));
   }
   
   /**Checks if the rectangles are equal;
   */
   public boolean equals(Rectangle rectangle){
      if(!(getClass() != rectangle.getClass())){
         return false;
      }else{
         return (this.width == rectangle.getWidth() && this.height == rectangle.getHeight());
      }
   }
   
   /**toString method
   */
   public String toString(){
      return super.toString()+" height "+this.height+" width "+this.width;
   }
}