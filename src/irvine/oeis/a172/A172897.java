package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172897 Number of n X n 0..6 arrays with row sums 14 and column sums 14.
 * @author Gregory Morse
 */
public class A172897 extends LambdaSequence {

  /** Construct the sequence. */
  public A172897() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 14, 14, 6));
  }
}
