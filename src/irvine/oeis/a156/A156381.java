package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156381 Number of 3 X 3 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156381 extends LambdaSequence {

  /** Construct the sequence. */
  public A156381() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(3, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
