package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172686 Number of 4*n X 4 0..2 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172686 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172686() {
    super(1, 2, n -> 4 * n, n -> 4, n -> 3, n -> 3 * n);
  }
}
