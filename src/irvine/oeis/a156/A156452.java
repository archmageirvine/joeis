package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156452 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 10.
 * rows summing to 10.
 * @author Gregory Morse
 */
public class A156452 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156452() {
    super(2, 10, Symmetry.BOTH_DIAGONALS);
  }
}
