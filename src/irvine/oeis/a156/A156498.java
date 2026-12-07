package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156498 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 36.
 * rows summing to 36.
 * @author Gregory Morse
 */
public class A156498 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156498() {
    super(1, 36, Symmetry.BOTH_DIAGONALS);
  }
}
