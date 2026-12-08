package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172922 Number of n X n 0..7 arrays with row sums 14 and column sums 14.
 * @author Gregory Morse
 */
public class A172922 extends LambdaSequence {

  /** Construct the sequence. */
  public A172922() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 14, 14, 7));
  }
}
