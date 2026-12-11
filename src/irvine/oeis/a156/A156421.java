package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156421 Number of 16 X 16 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156421 extends LambdaSequence {

  /** Construct the sequence. */
  public A156421() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(16, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
