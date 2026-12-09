package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156409 Number of 12 X 12 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * n.
 * @author Gregory Morse
 */
public class A156409 extends LambdaSequence {

  /** Construct the sequence. */
  public A156409() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(12, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
