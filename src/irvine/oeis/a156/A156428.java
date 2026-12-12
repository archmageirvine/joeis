package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156428 Number of 20 X 20 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156428 extends LambdaSequence {

  /** Construct the sequence. */
  public A156428() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(20, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
