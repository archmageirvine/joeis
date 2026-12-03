package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159369 Number of n X n arrays of squares of integers with every (n-2)X(n-2) subblock summing to 7.
 * @author Gregory Morse
 */
public class A159369 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159369() {
    super(4, 7, 2);
  }
}
