package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172628 Number of n X n 0..2 arrays with row sums 7 and column sums 7.
 * @author Gregory Morse
 */
public class A172628 extends LambdaSequence {

  /** Construct the sequence. */
  public A172628() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), 7, 7, 2));
  }
}
