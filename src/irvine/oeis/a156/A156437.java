package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156437 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 5.
 * @author Gregory Morse
 */
public class A156437 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156437() {
    super(2, 5, Symmetry.MAIN_DIAGONAL);
  }
}
