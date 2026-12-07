package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172777 Number of 4*n X 16 0..3 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172777 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172777() {
    super(1, 3, n -> 4 * n, n -> 16, n -> 4, n -> n);
  }
}
