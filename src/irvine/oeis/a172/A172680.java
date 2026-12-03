package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172680 Number of 4*n X n 0..2 arrays with row sums 3 and column sums 12.
 * @author Gregory Morse
 */
public class A172680 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172680() {
    super(1, 2, n -> 4 * n, n -> n, n -> 3, n -> 12);
  }
}
