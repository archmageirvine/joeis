package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156465 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 16.
 * to 16.
 * @author Gregory Morse
 */
public class A156465 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156465() {
    super(1, 16, Symmetry.QUARTER_TURN);
  }
}
