package irvine.oeis.a159;

import irvine.oeis.EqualSquareSubblockSumSequence;

/**
 * A159385 Number of n X n arrays of squares of integers with every (n-2)X(n-2) subblock summing to 11.
 * @author Gregory Morse
 */
public class A159385 extends EqualSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159385() {
    super(4, 11, 2);
  }
}
