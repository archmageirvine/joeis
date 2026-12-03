package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156445 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 8.
 * @author Gregory Morse
 */
public class A156445 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156445() {
    super(2, 8, Symmetry.MAIN_DIAGONAL);
  }
}
