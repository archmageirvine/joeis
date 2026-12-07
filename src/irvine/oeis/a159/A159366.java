package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159366 Number of n X n arrays of squares of integers with every (n-3)X(n-3) subblock summing to 6.
 * @author Gregory Morse
 */
public class A159366 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159366() {
    super(5, 6, 3);
  }
}
