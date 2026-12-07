package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156463 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 16.
 * 16.
 * @author Gregory Morse
 */
public class A156463 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156463() {
    super(1, 16, Symmetry.MAIN_DIAGONAL);
  }
}
