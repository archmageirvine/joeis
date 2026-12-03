package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172779 Number of 4*n X 3*n 0..3 arrays with row sums 3 and column sums 4.
 * @author Gregory Morse
 */
public class A172779 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172779() {
    super(1, 3, n -> 4 * n, n -> 3 * n, n -> 3, n -> 4);
  }
}
