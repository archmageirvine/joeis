package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156492 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 32.
 * rows summing to 32.
 * @author Gregory Morse
 */
public class A156492 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156492() {
    super(2, 32, Symmetry.BOTH_DIAGONALS);
  }
}
