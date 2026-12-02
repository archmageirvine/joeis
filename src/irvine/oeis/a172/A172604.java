package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172604 Number of 7*n X 14 0..1 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172604 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172604() {
    super(1, 1, n -> 7 * n, n -> 14, n -> 2, n -> n);
  }
}
