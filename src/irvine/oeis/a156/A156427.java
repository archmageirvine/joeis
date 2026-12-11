package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156427 Number of 19 X 19 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156427 extends LambdaSequence {

  /** Construct the sequence. */
  public A156427() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(19, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
