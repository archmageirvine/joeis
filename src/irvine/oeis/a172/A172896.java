package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172896 Number of n X n 0..6 arrays with row sums 15 and column sums 15.
 * @author Gregory Morse
 */
public class A172896 extends LambdaSequence {

  /** Construct the sequence. */
  public A172896() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 15, 15, 6));
  }
}
