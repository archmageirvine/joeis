package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172705 Number of 6*n X 12 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172705 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172705() {
    super(1, 2, n -> 6 * n, n -> 12, n -> 2, n -> n);
  }
}
