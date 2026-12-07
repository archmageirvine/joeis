package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172848 Number of 5*n X 2*n 0..4 arrays with row sums 4 and column sums 10.
 * @author Gregory Morse
 */
public class A172848 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172848() {
    super(1, 4, n -> 5 * n, n -> 2 * n, n -> 4, n -> 10);
  }
}
