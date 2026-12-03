package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172789 Number of 5*n X 5 0..3 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172789 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172789() {
    super(1, 3, n -> 5 * n, n -> 5, n -> 3, n -> 3 * n);
  }
}
