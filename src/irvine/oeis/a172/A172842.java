package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172842 Number of 4*n X n 0..4 arrays with row sums 4 and column sums 16.
 * @author Gregory Morse
 */
public class A172842 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172842() {
    super(1, 4, n -> 4 * n, n -> n, n -> 4, n -> 16);
  }
}
