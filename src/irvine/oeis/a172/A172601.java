package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172601 Number of 7*n X n 0..1 arrays with row sums 3 and column sums 21.
 * @author Gregory Morse
 */
public class A172601 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172601() {
    super(1, 1, n -> 7 * n, n -> n, n -> 3, n -> 21);
  }
}
