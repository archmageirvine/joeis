package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172691 Number of 5*n X 20 0..2 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172691 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172691() {
    super(1, 2, n -> 5 * n, n -> 20, n -> 4, n -> n);
  }
}
