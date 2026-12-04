package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156490 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 29.
 * rows summing to 29.
 * @author Gregory Morse
 */
public class A156490 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156490() {
    super(2, 29, Symmetry.BOTH_DIAGONALS);
  }
}
