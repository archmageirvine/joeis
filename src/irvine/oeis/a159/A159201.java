package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159201 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 4.
 * @author Gregory Morse
 */
public class A159201 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159201() {
    super(3, 3, 4);
  }
}
