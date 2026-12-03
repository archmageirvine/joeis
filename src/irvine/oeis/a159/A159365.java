package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159365 Number of n X n arrays of squares of integers with every (n-2)X(n-2) subblock summing to 6.
 * @author Gregory Morse
 */
public class A159365 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159365() {
    super(4, 6, 2);
  }
}
