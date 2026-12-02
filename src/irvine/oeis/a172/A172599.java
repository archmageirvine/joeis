package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172599 Number of 6*n X 12 0..1 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172599 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172599() {
    super(1, 1, n -> 6 * n, n -> 12, n -> 2, n -> n);
  }
}
