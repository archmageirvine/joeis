package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156464 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 16.
 * rows summing to 16.
 * @author Gregory Morse
 */
public class A156464 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156464() {
    super(1, 16, Symmetry.BOTH_DIAGONALS);
  }
}
