package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156502 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 38.
 * rows summing to 38.
 * @author Gregory Morse
 */
public class A156502 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156502() {
    super(3, 38, Symmetry.BOTH_DIAGONALS);
  }
}
