package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156386 Number of 5X5 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156386 extends LambdaSequence {

  /** Construct the sequence. */
  public A156386() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(5, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
