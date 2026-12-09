package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156477 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 22.
 * 22.
 * @author Gregory Morse
 */
public class A156477 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156477() {
    super(3, 22, Symmetry.MAIN_DIAGONAL);
  }
}
