package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172713 Number of 7*n X 7 0..2 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172713 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172713() {
    super(1, 2, n -> 7 * n, n -> 7, n -> 3, n -> 3 * n);
  }
}
