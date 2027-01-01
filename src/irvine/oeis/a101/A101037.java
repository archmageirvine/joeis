package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A101037 Triangle read by rows: T(n,1) = T(n,n) = n and for 1&lt;k&lt;n: T(n,k) = floor((T(n-1,k-1)+T(n-1,k))/2).
 * @author Gregory Morse
 */
public class A101037 extends Triangle {

  /** Construct the sequence. */
  public A101037() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.valueOf(n + 1) : get(n - 1, k - 1).add(get(n - 1, k)).divide2();
  }
}
