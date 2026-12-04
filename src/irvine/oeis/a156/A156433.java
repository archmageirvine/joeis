package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156433 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 3.
 * to 3.
 * @author Gregory Morse
 */
public class A156433 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156433() {
    super(3, 3, Symmetry.QUARTER_TURN);
  }
}
