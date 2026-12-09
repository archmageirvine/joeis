package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156412 Number of 13 X 13 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * n.
 * @author Gregory Morse
 */
public class A156412 extends LambdaSequence {

  /** Construct the sequence. */
  public A156412() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(13, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
