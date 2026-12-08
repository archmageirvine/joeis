package irvine.oeis.a226;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A226004 Number of pairs of orthogonal (-6,7) vectors of length 13*n.
 * @author Gregory Morse
 */
public class A226004 extends LambdaSequence {

  /** Construct the sequence. */
  public A226004() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 6, 7));
  }
}
