package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156398 Number of 9 X 9 arrays of squares of integers, symmetric about main diagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156398 extends LambdaSequence {

  /** Construct the sequence. */
  public A156398() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(9, Math.toIntExact(n), Symmetry.MAIN_DIAGONAL).next());
  }
}
