package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156487 Number of n X n arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to 27.
 * rows summing to 27.
 * @author Gregory Morse
 */
public class A156487 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156487() {
    super(3, 27, Symmetry.BOTH_DIAGONALS);
  }
}
