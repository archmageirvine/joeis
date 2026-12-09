package irvine.oeis.a350;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A350512 Triangle read by rows with T(n,0) = 1 for n &gt;= 0 and T(n,k) = binomial(n-1,k-1)*(2*k*(n-k) + n)/k for 0 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A350512 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A350512() {
    super(new long[] {1, -1, -1, 0, 2}, new long[] {1, -2, -2, 1, 2, 1});
  }
}
