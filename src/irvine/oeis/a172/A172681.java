package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172681 Number of 4*n X n 0..2 arrays with row sums 5 and column sums 20.
 * @author Gregory Morse
 */
public class A172681 extends LambdaSequence {

  /** Construct the sequence. */
  public A172681() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(4 * n), Math.toIntExact(n), 5, 20, 2));
  }
}
