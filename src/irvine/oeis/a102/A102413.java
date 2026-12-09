package irvine.oeis.a102;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A102413 Triangle read by rows: T(n,k) is the number of k-matchings in the n-sunlet graph (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A102413 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A102413() {
    super(new long[] {1, 0, 0, 0, 1}, new long[] {1, -1, -1, 0, -1});
  }
}
