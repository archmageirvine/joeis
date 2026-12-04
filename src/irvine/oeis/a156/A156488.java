package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156488 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 28.
 * to 28.
 * @author Gregory Morse
 */
public class A156488 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156488() {
    super(4, 28, Symmetry.QUARTER_TURN);
  }
}
