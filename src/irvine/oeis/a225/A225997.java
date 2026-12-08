package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225997 Number of pairs of orthogonal (-1,6) vectors of length 7*n.
 * @author Gregory Morse
 */
public class A225997 extends LambdaSequence {

  /** Construct the sequence. */
  public A225997() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 1, 6));
  }
}
