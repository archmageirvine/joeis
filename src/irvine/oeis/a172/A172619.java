package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172619 Number of n X n 0..2 arrays with row sums 14 and column sums 14.
 * @author Gregory Morse
 */
public class A172619 extends LambdaSequence {

  /** Construct the sequence. */
  public A172619() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 14, 14, 2));
  }
}
