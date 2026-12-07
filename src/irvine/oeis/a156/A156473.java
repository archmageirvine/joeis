package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156473 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 20.
 * rows summing to 20.
 * @author Gregory Morse
 */
public class A156473 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156473() {
    super(2, 20, Symmetry.BOTH_DIAGONALS);
  }
}
