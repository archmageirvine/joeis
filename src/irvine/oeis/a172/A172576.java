package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172576 Number of 4*n X n 0..1 arrays with row sums 5 and column sums 20.
 * @author Gregory Morse
 */
public class A172576 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172576() {
    super(1, 1, n -> 4 * n, n -> n, n -> 5, n -> 20);
  }
}
