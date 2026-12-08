package irvine.oeis.a118;

import irvine.oeis.triangle.PolynomialDifferenceTriangle;
import irvine.oeis.triangle.PolynomialDifferenceTriangle.Family;

/**
 * A118244 Triangle, rows = inverse binomial transforms of sequences generated from the Pell polynomials.
 * @author Gregory Morse
 */
public class A118244 extends PolynomialDifferenceTriangle {

  /** Construct the sequence. */
  public A118244() {
    super(0, Family.PELL);
  }
}
