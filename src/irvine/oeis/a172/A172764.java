package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172764 Number of 3*n X n 0..3 arrays with row sums 4 and column sums 12.
 * @author Gregory Morse
 */
public class A172764 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172764() {
    super(1, 3, n -> 3 * n, n -> n, n -> 4, n -> 12);
  }
}
