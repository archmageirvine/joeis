package irvine.oeis.a172;

import irvine.oeis.FixedWidthMarginMatrix;
import irvine.oeis.LambdaSequence;

/**
 * A172822 Number of n X n 0..4 arrays with row sums n and column sums n.
 * @author Gregory Morse
 */
public class A172822 extends LambdaSequence {

  /** Construct the sequence. */
  public A172822() {
    super(1, n -> FixedWidthMarginMatrix.count(Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), Math.toIntExact(n), 4));
  }
}
