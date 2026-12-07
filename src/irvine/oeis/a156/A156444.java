package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156444 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 7.
 * rows summing to 7.
 * @author Gregory Morse
 */
public class A156444 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156444() {
    super(4, 7, Symmetry.BOTH_DIAGONALS);
  }
}
