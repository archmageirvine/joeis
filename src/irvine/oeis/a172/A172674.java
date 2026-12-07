package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172674 Number of 3*n X 2*n 0..2 arrays with row sums 4 and column sums 6.
 * @author Gregory Morse
 */
public class A172674 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172674() {
    super(1, 2, n -> 3 * n, n -> 2 * n, n -> 4, n -> 6);
  }
}
