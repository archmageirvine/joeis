package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172591 Number of 5*n X 2*n 0..1 arrays with row sums 2 and column sums 5.
 * @author Gregory Morse
 */
public class A172591 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172591() {
    super(1, 1, n -> 5 * n, n -> 2 * n, n -> 2, n -> 5);
  }
}
