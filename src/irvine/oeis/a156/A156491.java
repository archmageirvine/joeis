package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156491 Number of n X n arrays of squares of integers, symmetric about main diagonal, with all rows summing to 32.
 * 32.
 * @author Gregory Morse
 */
public class A156491 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156491() {
    super(2, 32, Symmetry.MAIN_DIAGONAL);
  }
}
