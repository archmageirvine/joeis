package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225999 Number of pairs of orthogonal (-1,7) vectors of length 8*n.
 * @author Gregory Morse
 */
public class A225999 extends LambdaSequence {

  /** Construct the sequence. */
  public A225999() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 1, 7));
  }
}
