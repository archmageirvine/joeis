package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159218 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 17.
 * @author Gregory Morse
 */
public class A159218 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159218() {
    super(3, 3, 17);
  }
}
