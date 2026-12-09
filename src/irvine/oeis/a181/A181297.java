package irvine.oeis.a181;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A181297 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k even entries (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A181297 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181297() {
    super(new long[] {1, 0, 0, -2, 0, 0, 0, 0, 0, 0, 1}, new long[] {1, 0, -2, -3, 0, -2, 0, 0, 0, 0, 1, 0, 1});
  }
}
