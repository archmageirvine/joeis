package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156418 Number of 15 X 15 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156418 extends LambdaSequence {

  /** Construct the sequence. */
  public A156418() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(15, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
