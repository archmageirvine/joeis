package irvine.oeis.a118;

import irvine.oeis.triangle.PolynomialDifferenceTriangle;
import irvine.oeis.triangle.PolynomialDifferenceTriangle.Family;

/**
 * A118008 Triangle, rows = inverse binomial transforms of A118007 diagonals.
 * @author Gregory Morse
 */
public class A118008 extends PolynomialDifferenceTriangle {

  /** Construct the sequence. */
  public A118008() {
    super(0, Family.EVEN_LUCAS);
  }
}
