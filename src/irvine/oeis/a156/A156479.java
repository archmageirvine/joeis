package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156479 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 24.
 * 24.
 * @author Gregory Morse
 */
public class A156479 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156479() {
    super(3, 24, Symmetry.MAIN_DIAGONAL);
  }
}
