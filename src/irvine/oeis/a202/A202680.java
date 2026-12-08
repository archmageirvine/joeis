package irvine.oeis.a202;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A202680 Number of nX2 0..3 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A202680 extends LambdaSequence {

  /** Construct the sequence. */
  public A202680() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 2, 3));
  }
}
