package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156403 Number of 10 X 10 arrays of squares of integers, symmetric about both diagonal and antidiagonal, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156403 extends LambdaSequence {

  /** Construct the sequence. */
  public A156403() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(10, Math.toIntExact(n), Symmetry.BOTH_DIAGONALS).next());
  }
}
