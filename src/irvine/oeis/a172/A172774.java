package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172774 Number of 4*n X n 0..3 arrays with row sums 4 and column sums 16.
 * @author Gregory Morse
 */
public class A172774 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172774() {
    super(1, 3, n -> 4 * n, n -> n, n -> 4, n -> 16);
  }
}
