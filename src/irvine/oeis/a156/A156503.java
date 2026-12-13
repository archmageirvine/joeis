package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156503 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 40.
 * @author Gregory Morse
 */
public class A156503 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156503() {
    super(2, 40, Symmetry.MAIN_DIAGONAL);
  }
}
