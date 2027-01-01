package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403978 a(n) is the least x, 0 &lt; x &lt; n, such that n' = x' + (n-x)', or -1 if there is no such x, where ' is arithmetic derivative.
 * @author Sean A. Irvine
 */
public class A403978 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long t = Functions.ARD.l(++mN);
    for (long k = 1; k <= mN / 2; ++k) {
      if (Functions.ARD.l(k) + Functions.ARD.l(mN - k) == t) {
        return Z.valueOf(k);
      }
    }
    return Z.NEG_ONE;
  }
}

