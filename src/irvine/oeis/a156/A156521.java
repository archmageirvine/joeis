package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156521 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 64.
 * to 64.
 * @author Gregory Morse
 */
public class A156521 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156521() {
    super(1, 64, Symmetry.QUARTER_TURN);
  }
}
