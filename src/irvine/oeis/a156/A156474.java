package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156474 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 20.
 * to 20.
 * @author Gregory Morse
 */
public class A156474 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156474() {
    super(4, 20, Symmetry.QUARTER_TURN);
  }
}
