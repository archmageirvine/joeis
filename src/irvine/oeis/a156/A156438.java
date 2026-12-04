package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156438 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 5.
 * rows summing to 5.
 * @author Gregory Morse
 */
public class A156438 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156438() {
    super(2, 5, Symmetry.BOTH_DIAGONALS);
  }
}
