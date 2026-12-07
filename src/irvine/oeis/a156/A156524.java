package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156524 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 73.
 * rows summing to 73.
 * @author Gregory Morse
 */
public class A156524 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156524() {
    super(2, 73, Symmetry.BOTH_DIAGONALS);
  }
}
