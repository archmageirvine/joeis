package irvine.oeis.a203;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A203560 Number of nX4 0..2 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A203560 extends LambdaSequence {

  /** Construct the sequence. */
  public A203560() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 4, 2));
  }
}
