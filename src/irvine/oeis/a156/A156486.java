package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156486 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 27.
 * @author Gregory Morse
 */
public class A156486 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156486() {
    super(3, 27, Symmetry.MAIN_DIAGONAL);
  }
}
