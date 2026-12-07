package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156430 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 2.
 * rows summing to 2.
 * @author Gregory Morse
 */
public class A156430 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156430() {
    super(2, 2, Symmetry.BOTH_DIAGONALS);
  }
}
