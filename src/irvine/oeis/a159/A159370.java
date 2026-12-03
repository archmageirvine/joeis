package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159370 Number of n X n arrays of squares of integers with every (n-3)X(n-3) subblock summing to 7.
 * @author Gregory Morse
 */
public class A159370 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159370() {
    super(5, 7, 3);
  }
}
