package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172593 Number of 5*n X 10 0..1 arrays with row sums 4 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172593 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172593() {
    super(1, 1, n -> 5 * n, n -> 10, n -> 4, n -> 2 * n);
  }
}
