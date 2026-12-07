package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159209 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 9.
 * @author Gregory Morse
 */
public class A159209 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159209() {
    super(3, 3, 9);
  }
}
