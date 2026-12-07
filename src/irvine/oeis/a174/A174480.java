package irvine.oeis.a174;

import irvine.oeis.triangle.LambdaArray;

/**
 * A174480 Rectangular array of coefficients in successive iterations of x*exp(x), as read by antidiagonals.
 * @author Gregory Morse
 */
public class A174480 extends LambdaArray {

  /** Construct the sequence. */
  public A174480() {
    super(1, 1, 1, 1, new A174485()::iterationCoefficient);
  }
}
