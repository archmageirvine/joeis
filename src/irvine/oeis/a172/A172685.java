package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172685 Number of 4*n X 3*n 0..2 arrays with row sums 3 and column sums 4.
 * @author Gregory Morse
 */
public class A172685 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172685() {
    super(1, 2, n -> 4 * n, n -> 3 * n, n -> 3, n -> 4);
  }
}
