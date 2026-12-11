package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156383 Number of 4X4 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156383 extends LambdaSequence {

  /** Construct the sequence. */
  public A156383() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(4, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
