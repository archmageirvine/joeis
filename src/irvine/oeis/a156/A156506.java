package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156506 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 41.
 * rows summing to 41.
 * @author Gregory Morse
 */
public class A156506 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156506() {
    super(2, 41, Symmetry.BOTH_DIAGONALS);
  }
}
