package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156457 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 12.
 * to 12.
 * @author Gregory Morse
 */
public class A156457 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156457() {
    super(3, 12, Symmetry.QUARTER_TURN);
  }
}
