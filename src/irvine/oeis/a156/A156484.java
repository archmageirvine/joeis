package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156484 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 26.
 * @author Gregory Morse
 */
public class A156484 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156484() {
    super(2, 26, Symmetry.MAIN_DIAGONAL);
  }
}
