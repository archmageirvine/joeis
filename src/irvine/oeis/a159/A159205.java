package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159205 Number of n X n arrays of squares of integers with every 4X4 subblock summing to 5.
 * @author Gregory Morse
 */
public class A159205 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159205() {
    super(4, 4, 5);
  }
}
