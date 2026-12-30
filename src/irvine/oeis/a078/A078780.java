package irvine.oeis.a078;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A078780 Number of different digraphs on an n-cube.
 * @author Gregory Morse
 */
public class A078780 extends Sequence0 {

  private int mN = -1;

  private Z fixed(final int[] p, final int i, final int neg, final int order) {
    if (i < p.length) {
      final int len = p[i];
      final Z pos = fixed(p, i + 1, neg, Functions.LCM.i(order, len));
      p[i] = -len;
      final Z other = fixed(p, i + 1, neg + len, Functions.LCM.i(order, 2 * len));
      p[i] = len;
      return pos.add(other);
    }
    // A power can reverse an edge iff the only negative cycle is a singleton.
    if (neg == 1) {
      return Z.ZERO;
    }
    // Count directed edge orbits via fixed vertices and fixed coordinate directions.
    Z sum = Z.ZERO;
    for (int k = 1; k <= order; ++k) {
      int cycles = 0;
      int directions = 0;
      for (final int part : p) {
        final int len = Math.abs(part);
        final int d = Functions.GCD.i(k, len);
        if (part < 0 && ((k / d) & 1) != 0) {
          directions = 0;
          break;
        }
        cycles += d;
        if (len == d) {
          directions += len;
        }
      }
      sum = sum.add(Z.valueOf(directions).shiftLeft(cycles));
    }
    return Z.ONE.shiftLeft(sum.divide(2L * order).longValueExact());
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final IntegerPartition part = new IntegerPartition(mN);
    final int[] c = new int[mN + 1];
    Q sum = Q.ZERO;
    int[] p;
    while ((p = part.next()) != null) {
      IntegerPartition.toCountForm(p, c);
      sum = sum.add(new Q(fixed(p, 0, 0, 1), PartitionUtils.per(c).shiftLeft(p.length)));
    }
    return sum.toZ();
  }
}
