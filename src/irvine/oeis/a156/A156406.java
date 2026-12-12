package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156406 Number of 11 X 11 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156406 extends LambdaSequence {

  /** Construct the sequence. */
  public A156406() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(11, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
