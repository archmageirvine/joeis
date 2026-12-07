package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156511 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 49.
 * rows summing to 49.
 * @author Gregory Morse
 */
public class A156511 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156511() {
    super(1, 49, Symmetry.BOTH_DIAGONALS);
  }
}
