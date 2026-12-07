package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156459 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 13.
 * rows summing to 13.
 * @author Gregory Morse
 */
public class A156459 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156459() {
    super(2, 13, Symmetry.BOTH_DIAGONALS);
  }
}
