package irvine.oeis.a159;

import irvine.oeis.FixedSquareSubblockSumSequence;

/**
 * A159224 Number of n X n arrays of squares of integers with every 3X3 subblock summing to 22.
 * @author Gregory Morse
 */
public class A159224 extends FixedSquareSubblockSumSequence {

  /** Construct the sequence. */
  public A159224() {
    super(3, 3, 22);
  }
}
