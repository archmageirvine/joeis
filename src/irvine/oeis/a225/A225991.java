package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225991 Number of pairs of orthogonal (-1,4) vectors of length 5*n.
 * @author Gregory Morse
 */
public class A225991 extends LambdaSequence {

  /** Construct the sequence. */
  public A225991() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 1, 4));
  }
}
