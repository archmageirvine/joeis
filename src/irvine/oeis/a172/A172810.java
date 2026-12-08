package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172810 Number of n X n 0..4 arrays with row sums 12 and column sums 12.
 * @author Gregory Morse
 */
public class A172810 extends LambdaSequence {

  /** Construct the sequence. */
  public A172810() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 12, 12, 4));
  }
}
