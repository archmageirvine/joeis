package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172660 Number of 2*n X 4 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172660 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172660() {
    super(1, 2, n -> 2 * n, n -> 4, n -> 2, n -> n);
  }
}
