package irvine.oeis.a118;

import irvine.oeis.triangle.PolynomialDifferenceTriangle;
import irvine.oeis.triangle.PolynomialDifferenceTriangle.Family;

/**
 * A118980 Triangle read by rows: rows = inverse binomial transforms of columns of A309220.
 * @author Gregory Morse
 */
public class A118980 extends PolynomialDifferenceTriangle {

  /** Construct the sequence. */
  public A118980() {
    super(1, Family.SHIFTED_LUCAS);
  }
}
