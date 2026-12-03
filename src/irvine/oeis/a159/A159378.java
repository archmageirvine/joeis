package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159378 Number of n X n arrays of squares of integers with every (n-3)X(n-3) subblock summing to 9.
 * @author Gregory Morse
 */
public class A159378 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159378() {
    super(5, 9, 3);
  }
}
