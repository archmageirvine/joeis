package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172699 Number of 5*n X 5 0..2 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172699 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172699() {
    super(1, 2, n -> 5 * n, n -> 5, n -> 3, n -> 3 * n);
  }
}
