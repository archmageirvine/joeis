package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172796 Number of 7*n X 3*n 0..3 arrays with row sums 3 and column sums 7.
 * @author Gregory Morse
 */
public class A172796 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172796() {
    super(1, 3, n -> 7 * n, n -> 3 * n, n -> 3, n -> 7);
  }
}
