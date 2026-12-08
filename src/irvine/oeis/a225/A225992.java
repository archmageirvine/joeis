package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225992 Number of pairs of orthogonal (-3,4) vectors of length 7*n.
 * @author Gregory Morse
 */
public class A225992 extends LambdaSequence {

  /** Construct the sequence. */
  public A225992() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 3, 4));
  }
}
