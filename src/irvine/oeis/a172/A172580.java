package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172580 Number of 4*n X 8 0..1 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172580 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172580() {
    super(1, 1, n -> 4 * n, n -> 8, n -> 2, n -> n);
  }
}
