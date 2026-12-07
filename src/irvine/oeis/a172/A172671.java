package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172671 Number of 3*n X 6 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172671 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172671() {
    super(1, 2, n -> 3 * n, n -> 6, n -> 2, n -> n);
  }
}
