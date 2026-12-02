package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172546 Number of 2*n X n 0..1 arrays with row sums 10 and column sums 20.
 * @author Gregory Morse
 */
public class A172546 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172546() {
    super(1, 1, n -> 2 * n, n -> n, n -> 10, n -> 20);
  }
}
