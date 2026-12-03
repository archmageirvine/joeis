package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172770 Number of 3*n X 12 0..3 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172770 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172770() {
    super(1, 3, n -> 3 * n, n -> 12, n -> 4, n -> n);
  }
}
