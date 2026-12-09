package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156405 Number of 11 X 11 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * n.
 * @author Gregory Morse
 */
public class A156405 extends LambdaSequence {

  /** Construct the sequence. */
  public A156405() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(11, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
