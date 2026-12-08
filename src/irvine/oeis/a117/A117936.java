package irvine.oeis.a117;

import irvine.oeis.triangle.PolynomialDifferenceTriangle;
import irvine.oeis.triangle.PolynomialDifferenceTriangle.Family;

/**
 * A117936 Triangle, rows = inverse binomial transforms of A073133 columns.
 * @author Gregory Morse
 */
public class A117936 extends PolynomialDifferenceTriangle {

  /** Construct the sequence. */
  public A117936() {
    super(1, Family.FIBONACCI);
  }
}
