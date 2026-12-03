package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172829 Number of 2*n X 8 0..4 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172829 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172829() {
    super(1, 4, n -> 2 * n, n -> 8, n -> 4, n -> n);
  }
}
