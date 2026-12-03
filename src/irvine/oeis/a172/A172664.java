package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172664 Number of 3*n X n 0..2 arrays with row sums 4 and column sums 12.
 * @author Gregory Morse
 */
public class A172664 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172664() {
    super(1, 2, n -> 3 * n, n -> n, n -> 4, n -> 12);
  }
}
