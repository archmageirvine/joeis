package irvine.oeis.a226;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A226002 Number of pairs of orthogonal (-4,7) vectors of length 11*n.
 * @author Gregory Morse
 */
public class A226002 extends LambdaSequence {

  /** Construct the sequence. */
  public A226002() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 4, 7));
  }
}
