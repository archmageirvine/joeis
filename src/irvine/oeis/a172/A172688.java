package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172688 Number of 5*n X n 0..2 arrays with row sums 4 and column sums 20.
 * @author Gregory Morse
 */
public class A172688 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172688() {
    super(1, 2, n -> 5 * n, n -> n, n -> 4, n -> 20);
  }
}
