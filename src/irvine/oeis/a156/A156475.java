package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156475 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 21.
 * 21.
 * @author Gregory Morse
 */
public class A156475 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156475() {
    super(3, 21, Symmetry.MAIN_DIAGONAL);
  }
}
