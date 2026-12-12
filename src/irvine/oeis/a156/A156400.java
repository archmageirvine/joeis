package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156400 Number of 9 X 9 arrays of squares of integers, symmetric about the diagonal and under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156400 extends LambdaSequence {

  /** Construct the sequence. */
  public A156400() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(9, Math.toIntExact(n), Symmetry.DIHEDRAL).next());
  }
}
