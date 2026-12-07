package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172793 Number of 6*n X 18 0..3 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172793 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172793() {
    super(1, 3, n -> 6 * n, n -> 18, n -> 3, n -> n);
  }
}
