package irvine.oeis.a226;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A226003 Number of pairs of orthogonal (-5,7) vectors of length 12*n.
 * @author Gregory Morse
 */
public class A226003 extends LambdaSequence {

  /** Construct the sequence. */
  public A226003() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 5, 7));
  }
}
