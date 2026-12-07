package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156471 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 19.
 * rows summing to 19.
 * @author Gregory Morse
 */
public class A156471 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156471() {
    super(3, 19, Symmetry.BOTH_DIAGONALS);
  }
}
