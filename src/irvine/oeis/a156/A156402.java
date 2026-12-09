package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156402 Number of 10 X 10 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * n.
 * @author Gregory Morse
 */
public class A156402 extends LambdaSequence {

  /** Construct the sequence. */
  public A156402() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(10, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
