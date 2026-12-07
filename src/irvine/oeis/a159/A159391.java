package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159391 Number of n X n arrays of squares of integers with every (n-2)X(n-2) subblock summing to 13.
 * @author Gregory Morse
 */
public class A159391 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159391() {
    super(4, 13, 2);
  }
}
