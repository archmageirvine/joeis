package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225993 Number of pairs of orthogonal (-1,5) vectors of length 6*n.
 * @author Gregory Morse
 */
public class A225993 extends LambdaSequence {

  /** Construct the sequence. */
  public A225993() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 1, 5));
  }
}
