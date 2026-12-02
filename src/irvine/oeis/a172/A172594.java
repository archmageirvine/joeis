package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172594 Number of 5*n X 5 0..1 arrays with row sums 2 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172594 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172594() {
    super(1, 1, n -> 5 * n, n -> 5, n -> 2, n -> 2 * n);
  }
}
