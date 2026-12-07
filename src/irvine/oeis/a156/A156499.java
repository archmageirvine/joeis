package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156499 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 36.
 * to 36.
 * @author Gregory Morse
 */
public class A156499 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156499() {
    super(1, 36, Symmetry.QUARTER_TURN);
  }
}
