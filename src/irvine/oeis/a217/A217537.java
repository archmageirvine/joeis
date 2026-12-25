package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A217537 Triangle read by rows, T(n,k) = T(n-1,k-1) + k*T(n-1,k) + (k+1)*T(n-1,k+1), T(0,0) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A217537 extends Triangle {

  /** Construct the sequence. */
  public A217537() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return get(n - 1, k - 1).add(get(n - 1, k).multiply(k)).add(Z.valueOf(k).add(1).multiply(get(n - 1, k + 1)));
  }
}
