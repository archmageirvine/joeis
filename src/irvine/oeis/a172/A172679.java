package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172679 Number of 4*n X n 0..2 arrays with row sums 4 and column sums 16.
 * @author Gregory Morse
 */
public class A172679 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172679() {
    super(1, 2, n -> 4 * n, n -> n, n -> 4, n -> 16);
  }
}
