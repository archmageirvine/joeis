package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156489 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 29.
 * 29.
 * @author Gregory Morse
 */
public class A156489 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156489() {
    super(2, 29, Symmetry.MAIN_DIAGONAL);
  }
}
