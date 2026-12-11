package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156397 Number of 8X8 arrays of squares of integers, symmetric under 90 degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156397 extends LambdaSequence {

  /** Construct the sequence. */
  public A156397() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(8, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
