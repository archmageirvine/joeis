package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172612 Number of 8*n X 8 0..1 arrays with row sums 3 and column sums 3*n.
 * @author Gregory Morse
 */
public class A172612 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172612() {
    super(1, 1, n -> 8 * n, n -> 8, n -> 3, n -> 3 * n);
  }
}
