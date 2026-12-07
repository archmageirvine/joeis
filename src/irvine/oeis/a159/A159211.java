package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159211 Number of n X n arrays of squares of integers with every 3 X 3 subblock summing to 11.
 * @author Gregory Morse
 */
public class A159211 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159211() {
    super(3, 3, 11);
  }
}
