package irvine.oeis.a086;

/**
 * A086624 Main diagonal of square table A086623 of coefficients of f(x,y) that satisfies f(x,y) = (1-x*y)/((1-x)*(1-y)) + x*y*f(x,y)^2.
 * @author Sean A. Irvine
 */
public class A086624 extends A086623 {

  /** Construct the sequence. */
  public A086624() {
    super(Order.DIAGONAL);
  }
}
