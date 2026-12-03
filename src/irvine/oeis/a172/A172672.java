package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172672 Number of 3*n X 12 0..2 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172672 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172672() {
    super(1, 2, n -> 3 * n, n -> 12, n -> 4, n -> n);
  }
}
