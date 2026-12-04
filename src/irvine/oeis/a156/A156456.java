package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156456 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 12.
 * rows summing to 12.
 * @author Gregory Morse
 */
public class A156456 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156456() {
    super(3, 12, Symmetry.BOTH_DIAGONALS);
  }
}
