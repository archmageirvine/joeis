package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156388 Number of 6 X 6 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156388 extends LambdaSequence {

  /** Construct the sequence. */
  public A156388() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(6, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
