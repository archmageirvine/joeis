package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172608 Number of 7*n X 7 0..1 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172608 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172608() {
    super(1, 1, n -> 7 * n, n -> 7, n -> 3, n -> 3 * n);
  }
}
