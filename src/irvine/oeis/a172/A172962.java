package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172962 Number of n X n 0..9 arrays with row sums n and column sums n.
 * @author Gregory Morse
 */
public class A172962 extends LambdaSequence {

  /** Construct the sequence. */
  public A172962() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), 9));
  }
}
