package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156407 Number of 11 X 11 arrays of squares of integers, symmetric about the diagonal and under 90-degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156407 extends LambdaSequence {

  /** Construct the sequence. */
  public A156407() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(11, Math.toIntExact(n), Symmetry.DIHEDRAL).next());
  }
}
