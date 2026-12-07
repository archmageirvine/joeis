package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172792 Number of 6*n X n 0..3 arrays with row sums 3 and column sums 18.
 * @author Gregory Morse
 */
public class A172792 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172792() {
    super(1, 3, n -> 6 * n, n -> n, n -> 3, n -> 18);
  }
}
