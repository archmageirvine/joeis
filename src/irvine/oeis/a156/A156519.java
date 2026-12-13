package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156519 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 64.
 * @author Gregory Morse
 */
public class A156519 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156519() {
    super(1, 64, Symmetry.MAIN_DIAGONAL);
  }
}
