package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156460 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 14.
 * 14.
 * @author Gregory Morse
 */
public class A156460 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156460() {
    super(3, 14, Symmetry.MAIN_DIAGONAL);
  }
}
