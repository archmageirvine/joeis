package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156523 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 68.
 * rows summing to 68.
 * @author Gregory Morse
 */
public class A156523 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156523() {
    super(2, 68, Symmetry.BOTH_DIAGONALS);
  }
}
