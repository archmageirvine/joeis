package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225988 Number of pairs of orthogonal (-1,2) vectors of length 3*n.
 * @author Gregory Morse
 */
public class A225988 extends LambdaSequence {

  /** Construct the sequence. */
  public A225988() {
    super(1, n -> OrthogonalBinaryVectors.count(Math.toIntExact(n), 1, 2));
  }
}
