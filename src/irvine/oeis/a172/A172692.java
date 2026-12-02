package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172692 Number of 5*n X 10 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172692 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172692() {
    super(1, 2, n -> 5 * n, n -> 10, n -> 2, n -> n);
  }
}
