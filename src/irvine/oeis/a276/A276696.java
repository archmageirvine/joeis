package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A276696 Triangle read by rows, T(n,k) = T(n-1, k-1) + T(n-2, k) if k is odd, T(n-1, k-1) + T(n-1, k) if k is even, for k&lt;=0&lt;=n and n&gt;=2 with T(0,0)=T(1,0)=T(1,1)=0 and T(n,k)=0 when k&gt;n, k&lt;0, or n&lt;0.
 * @author Gregory Morse
 */
public class A276696 extends Triangle {

  /** Construct the sequence. */
  public A276696() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : get(n - 1, k - 1).add(get(n - 1 - (k & 1), k));
  }
}
