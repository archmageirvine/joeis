package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378303 Irregular triangular T: (row 1) = (1); (row n+1) = inverse runlength sequence of row n, starting with 1 if r = 3k for some k, and  2 otherwise. See Comments.
 * @author Gregory Morse
 */
public class A378303 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378303() {
    super(Output.ROWS, 0, 1, 2, 2);
  }
}
