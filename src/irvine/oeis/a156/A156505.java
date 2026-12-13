package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156505 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 41.
 * @author Gregory Morse
 */
public class A156505 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156505() {
    super(2, 41, Symmetry.MAIN_DIAGONAL);
  }
}
