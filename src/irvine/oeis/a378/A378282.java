package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378282 Irregular triangular T: (row 1) = (1); (row n+1) = inverse runlength sequence of row n, starting with 2 if r = 3k for some k, and 1 otherwise. See Comments.
 * @author Gregory Morse
 */
public class A378282 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378282() {
    super(Output.ROWS, 0, 1, 1, 2);
  }
}
