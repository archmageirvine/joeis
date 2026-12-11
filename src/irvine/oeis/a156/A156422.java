package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156422 Number of 16 X 16 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156422 extends LambdaSequence {

  /** Construct the sequence. */
  public A156422() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(16, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
