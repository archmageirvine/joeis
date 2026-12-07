package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159388 Number of n X n arrays of squares of integers with every (n-2)X(n-2) subblock summing to 12.
 * @author Gregory Morse
 */
public class A159388 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159388() {
    super(4, 12, 2);
  }
}
