package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156454 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 11.
 * rows summing to 11.
 * @author Gregory Morse
 */
public class A156454 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156454() {
    super(3, 11, Symmetry.BOTH_DIAGONALS);
  }
}
