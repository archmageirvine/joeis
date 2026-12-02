package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172684 Number of 4*n X 8 0..2 arrays with row sums 2 and column sums n.
 * @author Gregory Morse
 */
public class A172684 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172684() {
    super(1, 2, n -> 4 * n, n -> 8, n -> 2, n -> n);
  }
}
