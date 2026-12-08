package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225998 Number of pairs of orthogonal (-5,6) vectors of length 11*n.
 * @author Gregory Morse
 */
public class A225998 extends LambdaSequence {

  /** Construct the sequence. */
  public A225998() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 5, 6));
  }
}
