package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156425 Number of 17 X 17 arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156425 extends LambdaSequence {

  /** Construct the sequence. */
  public A156425() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(17, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
