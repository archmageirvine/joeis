package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172675 Number of 3*n X 3 0..2 arrays with row sums 2 and column sums 2*n.
 * @author Gregory Morse
 */
public class A172675 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172675() {
    super(1, 2, n -> 3 * n, n -> 3, n -> 2, n -> 2 * n);
  }
}
