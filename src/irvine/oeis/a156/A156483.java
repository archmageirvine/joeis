package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156483 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 25.
 * rows summing to 25.
 * @author Gregory Morse
 */
public class A156483 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156483() {
    super(1, 25, Symmetry.BOTH_DIAGONALS);
  }
}
