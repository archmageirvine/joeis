package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159382 Number of n X n arrays of squares of integers with every (n-3)X(n-3) subblock summing to 10.
 * @author Gregory Morse
 */
public class A159382 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159382() {
    super(5, 10, 3);
  }
}
