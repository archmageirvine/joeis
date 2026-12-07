package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172572 Number of 3*n X 6 0..1 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172572 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172572() {
    super(1, 1, n -> 3 * n, n -> 6, n -> 2, n -> n);
  }
}
