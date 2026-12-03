package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159220 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 18.
 * @author Gregory Morse
 */
public class A159220 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159220() {
    super(3, 3, 18);
  }
}
