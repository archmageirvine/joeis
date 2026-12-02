package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172602 Number of 7*n X n 0..1 arrays with row sums 2 and column sums 14.
 * @author Gregory Morse
 */
public class A172602 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172602() {
    super(1, 1, n -> 7 * n, n -> n, n -> 2, n -> 14);
  }
}
