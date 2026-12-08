package irvine.oeis.a202;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A202685 Number of nX7 0..3 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A202685 extends LambdaSequence {

  /** Construct the sequence. */
  public A202685() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 7, 3));
  }
}
