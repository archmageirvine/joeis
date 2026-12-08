package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172726 Number of n X n 0..3 arrays with row sums 18 and column sums 18.
 * @author Gregory Morse
 */
public class A172726 extends LambdaSequence {

  /** Construct the sequence. */
  public A172726() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 18, 18, 3));
  }
}
