package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156411 Number of 12 X 12 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156411 extends LambdaSequence {

  /** Construct the sequence. */
  public A156411() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(12, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
