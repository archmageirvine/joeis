package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172698 Number of 5*n X 3*n 0..2 arrays with row sums 3 and column sums 5.
 * @author Gregory Morse
 */
public class A172698 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172698() {
    super(1, 2, n -> 5 * n, n -> 3 * n, n -> 3, n -> 5);
  }
}
