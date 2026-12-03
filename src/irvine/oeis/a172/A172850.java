package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172850 Number of 5*n X 4*n 0..4 arrays with row sums 4 and column sums 5.
 * @author Gregory Morse
 */
public class A172850 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172850() {
    super(1, 4, n -> 5 * n, n -> 4 * n, n -> 4, n -> 5);
  }
}
