package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156466 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 17.
 * 17.
 * @author Gregory Morse
 */
public class A156466 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156466() {
    super(2, 17, Symmetry.MAIN_DIAGONAL);
  }
}
