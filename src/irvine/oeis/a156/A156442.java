package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156442 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 6.
 * to 6.
 * @author Gregory Morse
 */
public class A156442 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156442() {
    super(4, 6, Symmetry.QUARTER_TURN);
  }
}
