package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172717 Number of 8*n X 8 0..2 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172717 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172717() {
    super(1, 2, n -> 8 * n, n -> 8, n -> 3, n -> 3 * n);
  }
}
