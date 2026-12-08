package irvine.oeis.a226;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A226001 Number of pairs of orthogonal (-3,7) vectors of length 10*n.
 * @author Gregory Morse
 */
public class A226001 extends LambdaSequence {

  /** Construct the sequence. */
  public A226001() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 3, 7));
  }
}
