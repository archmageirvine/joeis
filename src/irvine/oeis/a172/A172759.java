package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172759 Number of 2*n X 8 0..3 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172759 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172759() {
    super(1, 3, n -> 2 * n, n -> 8, n -> 4, n -> n);
  }
}
