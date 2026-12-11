package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156396 Number of 8 X 8 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156396 extends LambdaSequence {

  /** Construct the sequence. */
  public A156396() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(8, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
