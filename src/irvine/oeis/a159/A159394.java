package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159394 Number of n X n arrays of squares of integers with every (n-2)X(n-2) subblock summing to 14.
 * @author Gregory Morse
 */
public class A159394 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159394() {
    super(4, 14, 2);
  }
}
