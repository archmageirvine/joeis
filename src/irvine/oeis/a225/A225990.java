package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225990 Number of pairs of orthogonal (-2,3) vectors of length 5*n.
 * @author Gregory Morse
 */
public class A225990 extends LambdaSequence {

  /** Construct the sequence. */
  public A225990() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 2, 3));
  }
}
