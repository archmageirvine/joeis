package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172584 Number of 4*n X 3*n 0..1 arrays with row sums 3 and column sums 4.
 * @author Gregory Morse
 */
public class A172584 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172584() {
    super(1, 1, n -> 4 * n, n -> 3 * n, n -> 3, n -> 4);
  }
}
