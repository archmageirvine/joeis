package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159212 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 12.
 * @author Gregory Morse
 */
public class A159212 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159212() {
    super(3, 3, 12);
  }
}
