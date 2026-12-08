package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225989 Number of pairs of orthogonal (-1,3) vectors of length 4*n.
 * @author Gregory Morse
 */
public class A225989 extends LambdaSequence {

  /** Construct the sequence. */
  public A225989() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 1, 3));
  }
}
