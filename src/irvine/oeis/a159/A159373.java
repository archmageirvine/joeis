package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159373 Number of n X n arrays of squares of integers with every (n-2)X(n-2) subblock summing to 8.
 * @author Gregory Morse
 */
public class A159373 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159373() {
    super(4, 8, 2);
  }
}
