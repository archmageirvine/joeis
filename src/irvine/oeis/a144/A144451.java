package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A144451 Triangle A(n,k) read by rows: A(n,1)=A(n,n)=1 and A(n,k) = A(n-2,k-1) - 2*A(n,k-1) + 1 for 1&lt;k&lt;n.
 * @author Gregory Morse
 */
public class A144451 extends Triangle {

  /** Construct the sequence. */
  public A144451() {
    setOffset(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : get(n - 2, k - 1).subtract(get(n, k - 1).multiply2()).add(1);
  }
}
