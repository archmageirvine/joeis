package irvine.oeis.a172;

import irvine.oeis.UniformMarginMatrix;

/**
 * A172586 Number of 5*n X n 0..1 arrays with row sums 2 and column sums 10.
 * @author Gregory Morse
 */
public class A172586 extends UniformMarginMatrix {

  /** Construct the sequence. */
  public A172586() {
    super(1, 1, n -> 5 * n, n -> n, n -> 2, n -> 10);
  }
}
