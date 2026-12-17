package irvine.oeis.a086;

/**
 * A086627 Main diagonal of square table A086626 of coefficients of x^n*y^k in f(x,y) that satisfies f(x,y) = (1-x*y)/((1-x)*(1-y)) + x*y*f(x,y)^3.
 * @author Sean A. Irvine
 */
public class A086627 extends A086626 {

  /** Construct the sequence. */
  public A086627() {
    super(Order.DIAGONAL);
  }
}
