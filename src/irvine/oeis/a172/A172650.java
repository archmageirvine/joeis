package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172650 Number of 2*n X n 0..2 arrays with row sums 5 and column sums 10.
 * @author Gregory Morse
 */
public class A172650 extends LambdaSequence {

  /** Construct the sequence. */
  public A172650() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), 5, 10, 2));
  }
}
