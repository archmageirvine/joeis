package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172661 Number of 2*n X 6 0..2 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172661 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172661() {
    super(1, 2, n -> 2 * n, n -> 6, n -> 3, n -> n);
  }
}
