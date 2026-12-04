package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156450 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 9.
 * to 9.
 * @author Gregory Morse
 */
public class A156450 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156450() {
    super(1, 9, Symmetry.QUARTER_TURN);
  }
}
