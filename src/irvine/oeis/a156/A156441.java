package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156441 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 6.
 * rows summing to 6.
 * @author Gregory Morse
 */
public class A156441 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156441() {
    super(3, 6, Symmetry.BOTH_DIAGONALS);
  }
}
