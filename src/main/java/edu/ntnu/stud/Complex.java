package edu.ntnu.stud;

public class Complex extends Vector2D{

  public Complex(double realPart, double imaginaryPart) {
    super(realPart, imaginaryPart);
  }

  public Complex sqrt() {
    double realPart = Math.sqrt((Math.sqrt(Math.pow(getX0(),2) + Math.pow(getX1(),2)) + getX0())/2);
    double imaginaryPart = Math.signum(getX1())
        * (Math.sqrt((Math.sqrt(Math.pow(getX0(),2) + Math.pow(getX1(),2)) - getX0())/2));
    return new Complex(realPart, imaginaryPart);
  }
}
