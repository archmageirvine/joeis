package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159203 Number of n X n arrays of squares of integers with every 5X5 subblock summing to 4.
 * @author Gregory Morse
 */
public class A159203 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159203() {
    super(5, 5, 4);
  }
}
