package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156493 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 32.
 * to 32.
 * @author Gregory Morse
 */
public class A156493 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156493() {
    super(2, 32, Symmetry.QUARTER_TURN);
  }
}
