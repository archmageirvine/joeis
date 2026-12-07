package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172768 Number of 3*n X 9 0..3 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172768 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172768() {
    super(1, 3, n -> 3 * n, n -> 9, n -> 3, n -> n);
  }
}
