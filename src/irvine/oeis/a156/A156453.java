package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156453 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 11.
 * 11.
 * @author Gregory Morse
 */
public class A156453 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156453() {
    super(3, 11, Symmetry.MAIN_DIAGONAL);
  }
}
