package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172662 Number of 2*n X n 0..2 arrays with row sums n and column sums 2*n.
 * @author Gregory Morse
 */
public class A172662 extends LambdaSequence {

  /** Construct the sequence. */
  public A172662() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(2 * n), Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(2 * n), 2));
  }
}
