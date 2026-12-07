package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172582 Number of 4*n X 12 0..1 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172582 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172582() {
    super(1, 1, n -> 4 * n, n -> 12, n -> 3, n -> n);
  }
}
