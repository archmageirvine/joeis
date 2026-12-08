package irvine.oeis.a226;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A226000 Number of pairs of orthogonal (-2,7) vectors of length 9*n.
 * @author Gregory Morse
 */
public class A226000 extends LambdaSequence {

  /** Construct the sequence. */
  public A226000() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 2, 7));
  }
}
