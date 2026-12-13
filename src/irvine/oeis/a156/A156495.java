package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156495 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 34.
 * @author Gregory Morse
 */
public class A156495 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156495() {
    super(2, 34, Symmetry.MAIN_DIAGONAL);
  }
}
