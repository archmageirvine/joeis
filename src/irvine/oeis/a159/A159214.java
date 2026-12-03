package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159214 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 14.
 * @author Gregory Morse
 */
public class A159214 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159214() {
    super(3, 3, 14);
  }
}
