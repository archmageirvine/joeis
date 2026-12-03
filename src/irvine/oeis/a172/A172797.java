package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172797 Number of 7*n X 7 0..3 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172797 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172797() {
    super(1, 3, n -> 7 * n, n -> 7, n -> 3, n -> 3 * n);
  }
}
