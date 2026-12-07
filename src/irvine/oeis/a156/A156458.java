package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156458 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 13.
 * 13.
 * @author Gregory Morse
 */
public class A156458 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156458() {
    super(2, 13, Symmetry.MAIN_DIAGONAL);
  }
}
