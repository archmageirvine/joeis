package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225995 Number of pairs of orthogonal (-3,5) vectors of length 8*n.
 * @author Gregory Morse
 */
public class A225995 extends LambdaSequence {

  /** Construct the sequence. */
  public A225995() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 3, 5));
  }
}
