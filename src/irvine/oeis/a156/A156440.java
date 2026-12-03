package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156440 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 6.
 * @author Gregory Morse
 */
public class A156440 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156440() {
    super(3, 6, Symmetry.MAIN_DIAGONAL);
  }
}
