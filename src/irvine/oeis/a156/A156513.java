package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156513 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 50.
 * rows summing to 50.
 * @author Gregory Morse
 */
public class A156513 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156513() {
    super(2, 50, Symmetry.BOTH_DIAGONALS);
  }
}
