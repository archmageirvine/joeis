package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172693 Number of 5*n X 15 0..2 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172693 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172693() {
    super(1, 2, n -> 5 * n, n -> 15, n -> 3, n -> n);
  }
}
