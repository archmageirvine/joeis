package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156449 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 9.
 * rows summing to 9.
 * @author Gregory Morse
 */
public class A156449 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156449() {
    super(1, 9, Symmetry.BOTH_DIAGONALS);
  }
}
