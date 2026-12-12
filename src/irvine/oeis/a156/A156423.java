package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156423 Number of 17 X 17 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156423 extends LambdaSequence {

  /** Construct the sequence. */
  public A156423() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(17, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
