package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156415 Number of 13 X 13 arrays of squares of integers, symmetric under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156415 extends LambdaSequence {

  /** Construct the sequence. */
  public A156415() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(13, Math.toIntExact(n), Symmetry.QUARTER_TURN).next());
  }
}
