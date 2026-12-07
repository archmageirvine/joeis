package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159213 Number of n X n arrays of squares of integers with every 3 X 3 subblock summing to 13.
 * @author Gregory Morse
 */
public class A159213 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159213() {
    super(3, 3, 13);
  }
}
