package irvine.oeis.a172;

import irvine.oeis.SmallMarginMatrix;

/**
 * A172787 Number of 5*n X 10 0..3 arrays with row sums 4 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172787 extends SmallMarginMatrix {

  /** Construct the sequence. */
  public A172787() {
    super(1, 3, n -> 5 * n, n -> 10, n -> 4, n -> 2 * n);
  }
}
