package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A193002 Triangle T(n,k)=0 (k odd), T(0,0)=-3, T(n,0)=1 (n &gt; 0) and T(n,k) = T(n-1,k) - T(n-2,k-2).
 * @author Gregory Morse
 */
public class A193002 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.valueOf(-3);
    }
    if (k == 0) {
      return Z.ONE;
    }
    return get(n - 1, k).subtract(get(n - 2, k - 2));
  }
}
