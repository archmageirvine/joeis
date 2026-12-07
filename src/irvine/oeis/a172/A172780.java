package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172780 Number of 4*n X 4 0..3 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172780 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172780() {
    super(1, 3, n -> 4 * n, n -> 4, n -> 3, n -> 3 * n);
  }
}
