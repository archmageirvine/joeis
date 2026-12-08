package irvine.oeis.a202;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A202682 Number of nX4 0..3 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A202682 extends LambdaSequence {

  /** Construct the sequence. */
  public A202682() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 4, 3));
  }
}
