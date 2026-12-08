package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156385 Number of 5 X 5 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156385 extends LambdaSequence {

  /** Construct the sequence. */
  public A156385() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(5, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
