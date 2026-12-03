package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159430 Number of n X n arrays of squares of integers with every (n-1)X(n-1) subblock summing to 32.
 * @author Gregory Morse
 */
public class A159430 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159430() {
    super(3, 32);
  }
}
