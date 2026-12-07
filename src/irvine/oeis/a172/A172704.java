package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172704 Number of 6*n X 18 0..2 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172704 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172704() {
    super(1, 2, n -> 6 * n, n -> 18, n -> 3, n -> n);
  }
}
