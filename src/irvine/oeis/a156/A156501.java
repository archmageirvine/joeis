package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156501 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 37.
 * rows summing to 37.
 * @author Gregory Morse
 */
public class A156501 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156501() {
    super(2, 37, Symmetry.BOTH_DIAGONALS);
  }
}
