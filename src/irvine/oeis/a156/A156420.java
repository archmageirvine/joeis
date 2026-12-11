package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156420 Number of 15 X 15 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156420 extends LambdaSequence {

  /** Construct the sequence. */
  public A156420() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(15, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
