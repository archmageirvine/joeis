package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156526 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 81.
 * rows summing to 81.
 * @author Gregory Morse
 */
public class A156526 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156526() {
    super(1, 81, Symmetry.BOTH_DIAGONALS);
  }
}
