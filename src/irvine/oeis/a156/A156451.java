package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156451 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 10.
 * 10.
 * @author Gregory Morse
 */
public class A156451 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156451() {
    super(2, 10, Symmetry.MAIN_DIAGONAL);
  }
}
