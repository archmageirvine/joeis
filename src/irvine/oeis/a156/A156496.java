package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156496 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 34.
 * rows summing to 34.
 * @author Gregory Morse
 */
public class A156496 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156496() {
    super(2, 34, Symmetry.BOTH_DIAGONALS);
  }
}
