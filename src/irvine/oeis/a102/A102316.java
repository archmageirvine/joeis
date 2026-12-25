package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A102316 Triangle, read by rows, where T(n,k) = T(n,k-1) + (k+1)*T(n-1,k) for n&gt;k&gt;0, T(n,0)=1 and T(n,n) = T(n,n-1) for n&gt;=0.
 * @author Gregory Morse
 */
public class A102316 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    return get(n, k - 1).add(Z.valueOf(k).add(1).multiply(get(n - 1, k)));
  }
}
