/**A program implementing the Triangle class
*
*Siyabonga Ground
*
*29 September 2024
*/

public class Triangle extends Shape{
   private double side1 = 1.0;
   private double side2 = 1.0;
   private double side3 = 1.0;

   public Triangle(){}
   
   /**A constructor taking in 3 arguments
   */ 
   public Triangle(double first, double second, double third){
      this.side1 = first;
      this.side2 = second;
      this.side3 = third;
   }
   
   /**A constructor of the Triangle class taking in 5 parameters
   */
   public Triangle(double first, double second, double third, String colour, boolean filled){
      super(colour, filled);
      this.side1 = first;
      this.side2 = second;
      this.side3 = third;
   }
   
   /**A method to get the first set
   */
   public double getSide1(){
      return this.side1;
   }

   /**A method that sets the first side
   */
   public void setSide1(double side){
      this.side1 = side;
   }

   /**A method to return the second side
   */
   public double getSide2(){
      return this.side2;
   }
   
   /**A method to set the second side
   */
   public void setSide2(double side){
      this.side2 = side;
   }
   
   /**A method to get the third side
   */
   public double getSide3(){
      return this.side3;
   }
   
   /**A method that set the third side
   */
   public void setSide3(double side){
      this.side3 = side;
   }
   
   /**method to get the area
   */
   public double getArea(){
      double heronsRule = (this.side1 + this.side2 + this.side3)/2;
      double area = Math.sqrt(heronsRule*(heronsRule-this.side1)*(heronsRule-this.side2)*(heronsRule-this.side3));
      return area;                                                                                              
   }
   
   /**method to get the perimeter of a triangle
   */
   public double getPerimeter(){
      return (this.side1+this.side2+this.side3);   
   }
   
   public boolean equals(Triangle triangle){
      if(this.getClass() != triangle.getClass()){
         return false;
      }else{
         return (this.side1 == triangle.getSide1() && this.side2==triangle.getSide2() && this.side3==triangle.getSide3());
      }
   
   }
   
   /**toString method of the triangle class
   */
   public String toString(){
      return super.toString()+" of sides "+this.side1+" "+this.side2+" "+this.side3;
   }

}