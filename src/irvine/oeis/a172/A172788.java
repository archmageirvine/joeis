package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172788 Number of 5*n X 3*n 0..3 arrays with row sums 3 and column sums 5.
 * @author Gregory Morse
 */
public class A172788 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172788() {
    super(1, 3, n -> 5 * n, n -> 3 * n, n -> 3, n -> 5);
  }
}
