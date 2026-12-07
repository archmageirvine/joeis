package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156435 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 4.
 * rows summing to 4.
 * @author Gregory Morse
 */
public class A156435 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156435() {
    super(1, 4, Symmetry.BOTH_DIAGONALS);
  }
}
