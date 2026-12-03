package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159207 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 7.
 * @author Gregory Morse
 */
public class A159207 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159207() {
    super(3, 3, 7);
  }
}
