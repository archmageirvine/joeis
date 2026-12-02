package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172595 Number of 5*n X 3*n 0..1 arrays with row sums 3 and column sums 5.
 * @author Gregory Morse
 */
public class A172595 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172595() {
    super(1, 1, n -> 5 * n, n -> 3 * n, n -> 3, n -> 5);
  }
}
