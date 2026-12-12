package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156413 Number of 13 X 13 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156413 extends LambdaSequence {

  /** Construct the sequence. */
  public A156413() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(13, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
