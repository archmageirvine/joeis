package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159215 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 15.
 * @author Gregory Morse
 */
public class A159215 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159215() {
    super(3, 3, 15);
  }
}
