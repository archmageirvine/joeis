package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172615 Number of 9*n X 18 0..1 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172615 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172615() {
    super(1, 1, n -> 9 * n, n -> 18, n -> 2, n -> n);
  }
}
