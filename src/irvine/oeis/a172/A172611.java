package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172611 Number of 8*n X 16 0..1 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172611 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172611() {
    super(1, 1, n -> 8 * n, n -> 16, n -> 2, n -> n);
  }
}
