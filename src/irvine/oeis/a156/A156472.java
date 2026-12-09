package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156472 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 20.
 * 20.
 * @author Gregory Morse
 */
public class A156472 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156472() {
    super(2, 20, Symmetry.MAIN_DIAGONAL);
  }
}
