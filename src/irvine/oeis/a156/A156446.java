package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156446 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 8.
 * rows summing to 8.
 * @author Gregory Morse
 */
public class A156446 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156446() {
    super(2, 8, Symmetry.BOTH_DIAGONALS);
  }
}
