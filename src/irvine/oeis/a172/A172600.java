package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172600 Number of 6*n X 18 0..1 arrays with row sums 3 and column sums n.
 * @author Gregory Morse
 */
public class A172600 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172600() {
    super(1, 1, n -> 6 * n, n -> 18, n -> 3, n -> n);
  }
}
