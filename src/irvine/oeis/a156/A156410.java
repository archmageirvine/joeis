package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156410 Number of 12 X 12 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156410 extends LambdaSequence {

  /** Construct the sequence. */
  public A156410() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(12, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
