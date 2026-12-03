package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172790 Number of 5*n X 4*n 0..3 arrays with row sums 4 and column sums 5.
 * @author Gregory Morse
 */
public class A172790 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172790() {
    super(1, 3, n -> 5 * n, n -> 4 * n, n -> 4, n -> 5);
  }
}
