package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172659 Number of 2*n X 8 0..2 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172659 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172659() {
    super(1, 2, n -> 2 * n, n -> 8, n -> 4, n -> n);
  }
}
