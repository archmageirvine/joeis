package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156443 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 7.
 * @author Gregory Morse
 */
public class A156443 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156443() {
    super(4, 7, Symmetry.MAIN_DIAGONAL);
  }
}
