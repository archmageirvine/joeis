package irvine.oeis.a156;

import irvine.oeis.SymmetricSquareMatrixMarginSequence;

/**
 * A156436 Number of n X n arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to 4.
 * to 4.
 * @author Gregory Morse
 */
public class A156436 extends SymmetricSquareMatrixMarginSequence {

  /** Construct the sequence. */
  public A156436() {
    super(1, 4, Symmetry.QUARTER_TURN);
  }
}
