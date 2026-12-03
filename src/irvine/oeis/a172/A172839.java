package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172839 Number of 3*n X 2*n 0..4 arrays with row sums 4 and column sums 6.
 * @author Gregory Morse
 */
public class A172839 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172839() {
    super(1, 4, n -> 3 * n, n -> 2 * n, n -> 4, n -> 6);
  }
}
