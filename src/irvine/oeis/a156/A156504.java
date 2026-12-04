package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156504 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 40.
 * rows summing to 40.
 * @author Gregory Morse
 */
public class A156504 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156504() {
    super(2, 40, Symmetry.BOTH_DIAGONALS);
  }
}
