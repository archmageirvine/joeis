package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156390 Number of 6X6 arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156390 extends LambdaSequence {

  /** Construct the sequence. */
  public A156390() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(6, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
