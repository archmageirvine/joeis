package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156426 Number of 18 X 18 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156426 extends LambdaSequence {

  /** Construct the sequence. */
  public A156426() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(18, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
