package irvine.oeis.a156;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;

/**
 * A156393 Number of 7X7 arrays of squares of integers, symmetric about the diagonal and under 90 degree rotation, with all rows summing to n.
 * @author Gregory Morse
 */
public class A156393 extends LambdaSequence {

  /** Construct the sequence. */
  public A156393() {
    super(0, n -> new SymmetricSquareMatrixMarginSequence(7, Math.toIntExact(n), Symmetry.DIHEDRAL).next());
  }
}
