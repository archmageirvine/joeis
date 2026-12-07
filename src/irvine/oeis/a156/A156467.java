package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156467 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 17.
 * rows summing to 17.
 * @author Gregory Morse
 */
public class A156467 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156467() {
    super(2, 17, Symmetry.BOTH_DIAGONALS);
  }
}
