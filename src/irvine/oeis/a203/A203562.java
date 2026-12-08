package irvine.oeis.a203;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A203562 Number of n X 6 0..2 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A203562 extends LambdaSequence {

  /** Construct the sequence. */
  public A203562() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 6, 2));
  }
}
