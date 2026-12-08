package irvine.oeis.a203;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A203563 Number of nX7 0..2 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A203563 extends LambdaSequence {

  /** Construct the sequence. */
  public A203563() {
    super(1, n -> EqualMarginMatrix.count(Math.toIntExact(n), 7, 2));
  }
}
