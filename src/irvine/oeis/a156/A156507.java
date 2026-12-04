package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156507 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 43.
 * rows summing to 43.
 * @author Gregory Morse
 */
public class A156507 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156507() {
    super(3, 43, Symmetry.BOTH_DIAGONALS);
  }
}
