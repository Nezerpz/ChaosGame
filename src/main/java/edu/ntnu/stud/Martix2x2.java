package edu.ntnu.stud;

public class Martix2x2 {
  private final double a00;
  private final double a01;
  private final double a10;
  private final double a11;

  public Martix2x2(double a00, double a01, double a10, double a11) {
    this.a00 = a00;
    this.a01 = a01;
    this.a10 = a10;
    this.a11 = a11;
  }

  public Vector2D multiply(Vector2D vector) {
    return new Vector2D(a00 * vector.getX0() + a01 * vector.getX1(), a10 * vector.getX0() + a11 * vector.getX1());
  }
}
