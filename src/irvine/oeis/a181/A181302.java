package irvine.oeis.a181;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A181302 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k columns with distinct entries (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A181302 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181302() {
    super(new long[] {1, -1, 0, -1, 0, 0, 1}, new long[] {1, -1, -2, -2, 0, 0, 2});
  }
}
