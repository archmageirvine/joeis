package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172799 Number of 8*n X 8 0..3 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172799 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172799() {
    super(1, 3, n -> 8 * n, n -> 8, n -> 3, n -> 3 * n);
  }
}
