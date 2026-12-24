package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402443 a(n) is the start x &gt; 1 with n odd steps before its first drop whose drop value T^L(x) is closest to x: the largest T^L(x)/x, L = A020914(n), T: x -&gt; x/2 (x even), (3x+1)/2 (x odd).
 * @author Sean A. Irvine
 */
public class A402443 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    final Z pow3n = Z.THREE.pow(n);
    final int l = pow3n.bitLength();
    final Z pow2l = Z.ONE.shiftLeft(l);
    Z r = Z.ZERO;
    Z p3 = Z.ONE;
    Z q3 = pow3n.divide(Z.THREE);
    for (int m = 0; m < n; ++m) {
      final Z p2 = Z.ONE.shiftLeft(p3.bitLength() - 1);
      r = r.add(q3.multiply(p2));
      p3 = p3.multiply(Z.THREE);
      if (m + 1 < n) {
        q3 = q3.divide(Z.THREE);
      }
    }
    // Search for the required minimum x
    Z c = Z.ZERO;
    Z d = Z.ZERO;
    Z x = Z.ONE;
    while (c.isZero() || x.multiply(d.multiply(pow2l).subtract(pow3n.multiply(c))).compareTo(r.multiply(c)) < 0) {
      x = x.add(1);
      Z y = x;
      int k = 0;
      while (y.compareTo(x) >= 0) {
        if (y.isOdd()) {
          y = y.multiply(Z.THREE).add(1).divide2();
          ++k;
        } else {
          y = y.divide2();
        }
      }
      if (k == n && (c.isZero() || y.multiply(c).compareTo(d.multiply(x)) > 0)) {
        c = x;
        d = y;
      }
    }
    return c;
  }
}
