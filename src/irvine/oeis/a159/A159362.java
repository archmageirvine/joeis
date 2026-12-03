package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159362 Number of n X n arrays of squares of integers with every (n-3)X(n-3) subblock summing to 5.
 * @author Gregory Morse
 */
public class A159362 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159362() {
    super(5, 5, 3);
  }
}
