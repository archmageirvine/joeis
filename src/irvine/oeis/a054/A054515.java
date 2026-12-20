package irvine.oeis.a054;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A054515 Number of ways to place non-intersecting diagonals in convex (n+2)-gon so as to create no quadrilaterals.
 * @author Sean A. Irvine
 */
public class A054515 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A054515() {
    super(0, "reversion((x-2*x^2+x^3-x^4)/(1-x))/x");
  }
}
