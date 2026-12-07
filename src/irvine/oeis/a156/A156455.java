package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156455 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 12.
 * 12.
 * @author Gregory Morse
 */
public class A156455 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156455() {
    super(3, 12, Symmetry.MAIN_DIAGONAL);
  }
}
