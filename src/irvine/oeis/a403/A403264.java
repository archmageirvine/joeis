package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a065.A065091;

/**
 * A403264 Primes p in the odd Ulam spiral such that the numbers at the four diagonal positions around p are also prime.
 * @author Sean A. Irvine
 */
public class A403264 extends A065091 {

  private boolean is(final Z x, final Z y) {
    return ZUtils.ulamValue(x, y).multiply2().subtract(1).isProbablePrime();
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final Z q = p.add(1).divide2(); // number in normal square spiral
      final Z[] xy = ZUtils.ulamCoords(q);
      final Z x = xy[0];
      final Z y = xy[1];
      if (is(x.add(1), y.add(1)) && is(x.add(1), y.subtract(1)) && is(x.subtract(1), y.add(1)) && is(x.subtract(1), y.subtract(1))) {
        return p;
      }
    }
  }
}
