package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156476 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 21.
 * rows summing to 21.
 * @author Gregory Morse
 */
public class A156476 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156476() {
    super(4, 21, Symmetry.BOTH_DIAGONALS);
  }
}
