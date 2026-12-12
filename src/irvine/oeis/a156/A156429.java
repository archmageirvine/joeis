package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156429 Number of 20 X 20 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156429 extends LambdaSequence {

  /** Construct the sequence. */
  public A156429() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(20, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
