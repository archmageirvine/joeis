package irvine.oeis.a117;

import irvine.oeis.triangle.PolynomialDifferenceTriangle;
import irvine.oeis.triangle.PolynomialDifferenceTriangle.Family;

/**
 * A117937 Triangle, rows = inverse binomial transforms of A117938 columns.
 * @author Gregory Morse
 */
public class A117937 extends PolynomialDifferenceTriangle {

  /** Construct the sequence. */
  public A117937() {
    super(1, Family.LUCAS);
  }
}
