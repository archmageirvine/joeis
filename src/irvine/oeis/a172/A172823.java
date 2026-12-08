package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172823 Number of 2*n X n 0..4 arrays with row sums 7 and column sums 14.
 * @author Gregory Morse
 */
public class A172823 extends LambdaSequence {

  /** Construct the sequence. */
  public A172823() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 7, 14, 4));
  }
}
