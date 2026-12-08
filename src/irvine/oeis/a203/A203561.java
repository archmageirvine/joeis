package irvine.oeis.a203;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A203561 Number of nX5 0..2 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A203561 extends LambdaSequence {

  /** Construct the sequence. */
  public A203561() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 5, 2));
  }
}
