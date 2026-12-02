package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172606 Number of 7*n X 7 0..1 arrays with row sums 2 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172606 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172606() {
    super(1, 1, n -> 7 * n, n -> 7, n -> 2, n -> 2 * n);
  }
}
