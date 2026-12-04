package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156520 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 64.
 * rows summing to 64.
 * @author Gregory Morse
 */
public class A156520 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156520() {
    super(1, 64, Symmetry.BOTH_DIAGONALS);
  }
}
