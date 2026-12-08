package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172566 Number of 3*n X n 0..1 arrays with row sums 6 and column sums 18.
 * @author Gregory Morse
 */
public class A172566 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172566() {
    super(1, 1, n -> 3 * n, n -> n, n -> 6, n -> 18);
  }
}
