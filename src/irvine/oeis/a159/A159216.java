package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159216 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 16.
 * @author Gregory Morse
 */
public class A159216 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159216() {
    super(3, 3, 16);
  }
}
