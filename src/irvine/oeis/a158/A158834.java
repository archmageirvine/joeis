package irvine.oeis.a158;

import irvine.oeis.LambdaSequence;

/**
 * A158834 A diagonal in the array A158825 of coefficients of successive iterations of x*C(x), where C(x) is the Catalan function (A000108).
 * Catalan function (A000108).
 * @author Gregory Morse
 */
public class A158834 extends LambdaSequence {

  /** Construct the sequence. */
  public A158834() {
    super(1, new A158835().iterateDiagonal(2));
  }
}
