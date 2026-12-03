package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156448 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 9.
 * @author Gregory Morse
 */
public class A156448 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156448() {
    super(1, 9, Symmetry.MAIN_DIAGONAL);
  }
}
