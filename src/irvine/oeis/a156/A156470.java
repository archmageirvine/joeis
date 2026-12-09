package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156470 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 19.
 * 19.
 * @author Gregory Morse
 */
public class A156470 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156470() {
    super(3, 19, Symmetry.MAIN_DIAGONAL);
  }
}
