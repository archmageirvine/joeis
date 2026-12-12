package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156408 Number of 11 X 11 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156408 extends LambdaSequence {

  /** Construct the sequence. */
  public A156408() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(11, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
