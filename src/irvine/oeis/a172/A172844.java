package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172844 Number of 4*n X 16 0..4 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172844 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172844() {
    super(1, 4, n -> 4 * n, n -> 16, n -> 4, n -> n);
  }
}
