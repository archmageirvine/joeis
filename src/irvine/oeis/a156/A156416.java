package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156416 Number of 14 X 14 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156416 extends LambdaSequence {

  /** Construct the sequence. */
  public A156416() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(14, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
