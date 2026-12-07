package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156480 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 24.
 * rows summing to 24.
 * @author Gregory Morse
 */
public class A156480 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156480() {
    super(3, 24, Symmetry.BOTH_DIAGONALS);
  }
}
