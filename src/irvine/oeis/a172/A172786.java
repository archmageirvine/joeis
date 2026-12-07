package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172786 Number of 5*n X 2*n 0..3 arrays with row sums 4 and column sums 10.
 * @author Gregory Morse
 */
public class A172786 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172786() {
    super(1, 3, n -> 5 * n, n -> 2 * n, n -> 4, n -> 10);
  }
}
