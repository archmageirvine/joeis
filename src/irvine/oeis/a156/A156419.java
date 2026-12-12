package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156419 Number of 15 X 15 arrays of squares of integers, symmetric about the diagonal and under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156419 extends LambdaSequence {

  /** Construct the sequence. */
  public A156419() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(15, Math.toIntExact(n), Symmetry.DIHEDRAL).next());
  }
}
