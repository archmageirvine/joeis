package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172856 Number of n X n 0..5 arrays with row sums 12 and column sums 12.
 * @author Gregory Morse
 */
public class A172856 extends LambdaSequence {

  /** Construct the sequence. */
  public A172856() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 12, 12, 5));
  }
}
