package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172570 Number of 3*n X 12 0..1 arrays with row sums 4 and column sums n.
 * @author Gregory Morse
 */
public class A172570 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172570() {
    super(1, 1, n -> 3 * n, n -> 12, n -> 4, n -> n);
  }
}
