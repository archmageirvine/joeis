package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172763 Number of 3*n X n 0..3 arrays with row sums 3 and column sums 9.
 * @author Gregory Morse
 */
public class A172763 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172763() {
    super(1, 3, n -> 3 * n, n -> n, n -> 3, n -> 9);
  }
}
