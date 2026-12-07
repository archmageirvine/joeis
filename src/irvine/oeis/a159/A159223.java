package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159223 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 21.
 * @author Gregory Morse
 */
public class A159223 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159223() {
    super(3, 3, 21);
  }
}
