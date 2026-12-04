package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156514 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 51.
 * rows summing to 51.
 * @author Gregory Morse
 */
public class A156514 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156514() {
    super(3, 51, Symmetry.BOTH_DIAGONALS);
  }
}
