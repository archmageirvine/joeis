package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156469 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 18.
 * rows summing to 18.
 * @author Gregory Morse
 */
public class A156469 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156469() {
    super(2, 18, Symmetry.BOTH_DIAGONALS);
  }
}
