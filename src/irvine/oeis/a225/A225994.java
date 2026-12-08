package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225994 Number of pairs of orthogonal (-2,5) vectors of length 7*n.
 * @author Gregory Morse
 */
public class A225994 extends LambdaSequence {

  /** Construct the sequence. */
  public A225994() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 2, 5));
  }
}
