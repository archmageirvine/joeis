package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156462 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 15.
 * rows summing to 15.
 * @author Gregory Morse
 */
public class A156462 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156462() {
    super(4, 15, Symmetry.BOTH_DIAGONALS);
  }
}
