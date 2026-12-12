package irvine.oeis.a119;

import irvine.oeis.triangle.BoundedColumnGeneratingFunctionTriangle;

/**
 * A119808 Triangle read by rows: T(n,k) is the number of ternary words of length n having k runs of consecutive 0's (0&lt;=k&lt;=ceiling(n/2)).
 * @author Gregory Morse
 */
public class A119808 extends BoundedColumnGeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A119808() {
    super(new long[] {1, -1, 1}, new long[] {1, -3, 0, 2, -2}, n -> (n + 1) / 2);
  }
}
