package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A230698 Triangle read by rows: T(n,k) = T(n-1,k-1) + n*T(n-2,k); T(0,0) = T(1,0) = T(1,1) = 1, T(n,k) = 0 if k&gt;n or if k&lt;0.
 * @author Gregory Morse
 */
public class A230698 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 1) {
      return Z.ONE;
    }
    return get(n - 1, k - 1).add(get(n - 2, k).multiply(n));
  }
}
