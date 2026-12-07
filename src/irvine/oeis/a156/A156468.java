package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156468 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 18.
 * 18.
 * @author Gregory Morse
 */
public class A156468 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156468() {
    super(2, 18, Symmetry.MAIN_DIAGONAL);
  }
}
