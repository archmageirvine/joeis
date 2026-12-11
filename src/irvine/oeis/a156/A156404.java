package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156404 Number of 10 X 10 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156404 extends LambdaSequence {

  /** Construct the sequence. */
  public A156404() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(10, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
