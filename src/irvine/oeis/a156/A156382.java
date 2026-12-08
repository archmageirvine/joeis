package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156382 Number of 4X4 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156382 extends LambdaSequence {

  /** Construct the sequence. */
  public A156382() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(4, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
