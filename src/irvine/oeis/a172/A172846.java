package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172846 Number of 5*n X n 0..4 arrays with row sums 4 and column sums 20.
 * @author Gregory Morse
 */
public class A172846 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172846() {
    super(1, 4, n -> 5 * n, n -> n, n -> 4, n -> 20);
  }
}
