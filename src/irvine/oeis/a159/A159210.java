package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159210 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 10.
 * @author Gregory Morse
 */
public class A159210 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159210() {
    super(3, 3, 10);
  }
}
