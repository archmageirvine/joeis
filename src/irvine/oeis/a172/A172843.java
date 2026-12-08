package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172843 Number of 4*n X n 0..4 arrays with row sums 5 and column sums 20.
 * @author Gregory Morse
 */
public class A172843 extends LambdaSequence {

  /** Construct the sequence. */
  public A172843() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(4 * n), Math.toIntExact(n), 5, 20, 4));
  }
}
