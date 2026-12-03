package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172784 Number of 5*n X 15 0..3 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172784 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172784() {
    super(1, 3, n -> 5 * n, n -> 15, n -> 3, n -> n);
  }
}
