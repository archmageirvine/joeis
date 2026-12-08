package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225996 Number of pairs of orthogonal (-4,5) vectors of length 9*n.
 * @author Gregory Morse
 */
public class A225996 extends LambdaSequence {

  /** Construct the sequence. */
  public A225996() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 4, 5));
  }
}
