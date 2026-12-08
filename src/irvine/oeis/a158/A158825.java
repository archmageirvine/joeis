package irvine.oeis.a158;

import irvine.oeis.triangle.LambdaArray;

/**
 * A158825 Square array of coefficients in the successive iterations of x*C(x) = (1-sqrt(1-4*x))/2 where C(x) is the g.f. of the Catalan numbers (A000108); read by antidiagonals.
 * g.f. of the Catalan numbers (A000108); read by antidiagonals.
 * @author Gregory Morse
 */
public class A158825 extends LambdaArray {

  /** Construct the sequence. */
  public A158825() {
    super(1, 1, 1, 1, new A158835()::iterationCoefficient);
  }
}
