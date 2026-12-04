package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156481 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 24.
 * to 24.
 * @author Gregory Morse
 */
public class A156481 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156481() {
    super(4, 24, Symmetry.QUARTER_TURN);
  }
}
