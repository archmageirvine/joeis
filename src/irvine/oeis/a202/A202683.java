package irvine.oeis.a202;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A202683 Number of nX5 0..3 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A202683 extends LambdaSequence {

  /** Construct the sequence. */
  public A202683() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 5, 3));
  }
}
