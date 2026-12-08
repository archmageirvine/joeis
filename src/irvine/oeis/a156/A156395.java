package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156395 Number of 8X8 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156395 extends LambdaSequence {

  /** Construct the sequence. */
  public A156395() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(8, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
