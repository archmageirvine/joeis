package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A108032 Triangle T(n,k), 0&lt;=k&lt;=n, read by rows, defined by : T(0,0) = 1, T(n,k) = 0 if n&lt;k or if k&lt;0, T(n,k) = k*T(n-1, k-1) + (2n-2k-1)*T(n-1, k).
 * @author Gregory Morse
 */
public class A108032 extends Triangle {

  /** Construct the sequence. */
  public A108032() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k - 1).multiply(k).add(get(n - 1, k).multiply(2L * (n - k) - 1));
  }
}
