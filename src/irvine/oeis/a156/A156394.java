package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156394 Number of 7X7 arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156394 extends LambdaSequence {

  /** Construct the sequence. */
  public A156394() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(7, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
