package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156391 Number of 7X7 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156391 extends LambdaSequence {

  /** Construct the sequence. */
  public A156391() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(7, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
