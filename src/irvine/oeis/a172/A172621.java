package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172621 Number of n X n 0..2 arrays with row sums 11 and column sums 11.
 * @author Gregory Morse
 */
public class A172621 extends LambdaSequence {

  /** Construct the sequence. */
  public A172621() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 11, 11, 2));
  }
}
