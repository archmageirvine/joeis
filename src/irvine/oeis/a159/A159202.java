package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159202 Number of n X n arrays of squares of integers with every 4X4 subblock summing to 4.
 * @author Gregory Morse
 */
public class A159202 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159202() {
    super(4, 4, 4);
  }
}
