package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172932 Number of n X n 0..7 arrays with row sums n and column sums n.
 * @author Gregory Morse
 */
public class A172932 extends LambdaSequence {

  /** Construct the sequence. */
  public A172932() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), 7));
  }
}
