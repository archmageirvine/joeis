package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172653 Number of 2*n X n 0..2 arrays with row sums 4 and column sums 8.
 * @author Gregory Morse
 */
public class A172653 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172653() {
    super(1, 2, n -> 2 * n, n -> n, n -> 4, n -> 8);
  }
}
