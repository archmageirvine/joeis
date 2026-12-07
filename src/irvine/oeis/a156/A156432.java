package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156432 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 3.
 * rows summing to 3.
 * @author Gregory Morse
 */
public class A156432 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156432() {
    super(3, 3, Symmetry.BOTH_DIAGONALS);
  }
}
