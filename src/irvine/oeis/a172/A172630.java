package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172630 Number of n X n 0..2 arrays with row sums 18 and column sums 18.
 * @author Gregory Morse
 */
public class A172630 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172630() {
    super(1, 2, n -> n, n -> n, n -> 18, n -> 18);
  }
}
