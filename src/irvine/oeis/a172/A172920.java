package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172920 Number of n X n 0..7 arrays with row sums 10 and column sums 10.
 * @author Gregory Morse
 */
public class A172920 extends LambdaSequence {

  /** Construct the sequence. */
  public A172920() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 10, 10, 7));
  }
}
