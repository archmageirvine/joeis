package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172590 Number of 5*n X 15 0..1 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172590 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172590() {
    super(1, 1, n -> 5 * n, n -> 15, n -> 3, n -> n);
  }
}
