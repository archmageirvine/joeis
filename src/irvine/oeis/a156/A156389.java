package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156389 Number of 6X6 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156389 extends LambdaSequence {

  /** Construct the sequence. */
  public A156389() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(6, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
