package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159374 Number of n X n arrays of squares of integers with every (n-3)X(n-3) subblock summing to 8.
 * @author Gregory Morse
 */
public class A159374 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159374() {
    super(5, 8, 3);
  }
}
