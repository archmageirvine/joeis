package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172690 Number of 5*n X n 0..2 arrays with row sums 3 and column sums 15.
 * @author Gregory Morse
 */
public class A172690 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172690() {
    super(1, 2, n -> 5 * n, n -> n, n -> 3, n -> 15);
  }
}
