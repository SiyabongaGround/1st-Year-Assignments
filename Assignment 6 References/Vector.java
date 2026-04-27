//A program that represents a vector in 2 dimensions
//Siyabonga Ground
//19 September 2024

import java.util.Scanner;

public class Vector{
   private double Vx;
   private double Vy;

   public Vector(double xVector, double yVector){
      this.Vx = xVector;
      this.Vy = yVector;
   
   }
   
   //getting the magnitude of the two vectors
   public double getMagnitude(){
      return Math.sqrt((this.Vx*this.Vx) + (this.Vy*this.Vy));
   }
   
   //obtaining the addition for the two vectors
   public Vector add(Vector other){
      double v1 = this.Vx + other.Vx;
      double v2 = this.Vy + other.Vy;
      
      return new Vector(v1, v2); 
   }
   
   //multiplying the given vector by a multiplier m
   public Vector multiply(double m){
      double v1 = this.Vx * m;
      double v2 = this.Vy * m;
      
      return new Vector(v1, v2);
   
   }
   
   //Obtaining the dot product of the two vectors
   public double dotProduct(Vector other){
      double xProduct = this.Vx*other.Vx;
      double yProduct = this.Vy*other.Vy;
      
      return xProduct + yProduct;
   }
   
   //overrided string method to return string representation without it being called explicitly
   @Override
   public String toString(){
      double v1 = Vx;
      double v2 = Vy;
      
      return "v = ("+String.format("%.2f", v1)+", "+String.format("%.2f", v2)+")";
   
   }

}