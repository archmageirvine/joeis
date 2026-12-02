package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172585 Number of 5*n X n 0..1 arrays with row sums 4 and column sums 20.
 * @author Gregory Morse
 */
public class A172585 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172585() {
    super(1, 1, n -> 5 * n, n -> n, n -> 4, n -> 20);
  }
}
