package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159208 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 8.
 * @author Gregory Morse
 */
public class A159208 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159208() {
    super(3, 3, 8);
  }
}
