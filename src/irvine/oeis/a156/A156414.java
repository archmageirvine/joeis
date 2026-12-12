package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156414 Number of 13 X 13 arrays of squares of integers, symmetric about the diagonal and under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156414 extends LambdaSequence {

  /** Construct the sequence. */
  public A156414() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(13, Math.toIntExact(n), Symmetry.DIHEDRAL).next());
  }
}
