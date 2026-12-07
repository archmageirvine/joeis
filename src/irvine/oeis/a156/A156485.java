package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156485 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 26.
 * rows summing to 26.
 * @author Gregory Morse
 */
public class A156485 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156485() {
    super(2, 26, Symmetry.BOTH_DIAGONALS);
  }
}
