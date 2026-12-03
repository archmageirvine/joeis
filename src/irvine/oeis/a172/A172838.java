package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172838 Number of 3*n X 12 0..4 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172838 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172838() {
    super(1, 4, n -> 3 * n, n -> 12, n -> 4, n -> n);
  }
}
