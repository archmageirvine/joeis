package irvine.oeis.a202;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A202684 Number of nX6 0..3 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A202684 extends LambdaSequence {

  /** Construct the sequence. */
  public A202684() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 6, 3));
  }
}
