package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156434 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 4.
 * @author Gregory Morse
 */
public class A156434 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156434() {
    super(1, 4, Symmetry.MAIN_DIAGONAL);
  }
}
