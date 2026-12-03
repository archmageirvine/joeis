package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172712 Number of 7*n X 3*n 0..2 arrays with row sums 3 and column sums 7.
 * @author Gregory Morse
 */
public class A172712 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172712() {
    super(1, 2, n -> 7 * n, n -> 3 * n, n -> 3, n -> 7);
  }
}
