package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156417 Number of 14 X 14 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156417 extends LambdaSequence {

  /** Construct the sequence. */
  public A156417() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(14, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
