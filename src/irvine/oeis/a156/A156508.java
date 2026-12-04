package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156508 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 44.
 * rows summing to 44.
 * @author Gregory Morse
 */
public class A156508 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156508() {
    super(3, 44, Symmetry.BOTH_DIAGONALS);
  }
}
