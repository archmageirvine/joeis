package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156497 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 36.
 * @author Gregory Morse
 */
public class A156497 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156497() {
    super(1, 36, Symmetry.MAIN_DIAGONAL);
  }
}
