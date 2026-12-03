package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159206 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 6.
 * @author Gregory Morse
 */
public class A159206 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159206() {
    super(3, 3, 6);
  }
}
