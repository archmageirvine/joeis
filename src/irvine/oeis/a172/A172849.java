package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172849 Number of 5*n X 10 0..4 arrays with row sums 4 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172849 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172849() {
    super(1, 4, n -> 5 * n, n -> 10, n -> 4, n -> 2 * n);
  }
}
