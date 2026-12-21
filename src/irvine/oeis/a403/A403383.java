package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicArray;

/**
 * A403383 Number of partitions of n into positive nonintegral fractions p/q in lowest terms with 1 &lt;= p &lt;= n and 2 &lt;= q &lt;= n.
 * @author Sean A. Irvine
 */
public class A403383 extends Sequence1 {

  private int mN = 0;

  private Z get(final LongDynamicArray<Z> ways, final long pos) {
    final Z w = ways.get(pos);
    return w == null ? Z.ZERO : w;
  }

  @Override
  public Z next() {
    ++mN;
    Z lcm = Z.ONE;
    for (int k = 2; k <= mN; ++k) {
      lcm = Functions.LCM.z(lcm, k);
    }
    final long l = lcm.longValueExact();
    final long limit = lcm.multiply(mN).longValueExact();
    final LongDynamicArray<Z> ways = new LongDynamicArray<>();
    ways.set(0, Z.ONE);
    for (int q = 2; q <= mN; ++q) {
      final long step = l / q;
      for (int p = 1; p <= mN; ++p) {
        if (Functions.GCD.l(p, q) == 1) {
          final long d = step * p;
          for (long j = d; j <= limit; ++j) {
            ways.set(j, get(ways, j).add(get(ways, j - d)));
          }
        }
      }
    }
    return get(ways, limit);
  }
}
