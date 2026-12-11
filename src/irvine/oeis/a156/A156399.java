package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156399 Number of 9 X 9 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156399 extends LambdaSequence {

  /** Construct the sequence. */
  public A156399() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(9, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
