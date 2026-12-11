package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156392 Number of 7 X 7 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156392 extends LambdaSequence {

  /** Construct the sequence. */
  public A156392() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(7, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
