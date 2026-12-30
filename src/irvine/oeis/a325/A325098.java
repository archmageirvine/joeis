package irvine.oeis.a325;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A325098 Number of binary carry-connected integer partitions of n.
 * @author Gregory Morse
 */
public class A325098 extends Sequence0 {

  private final List<Z[]> mConnected = new ArrayList<>();
  private Z[][] mAll = {{Z.ONE}};

  private void extend(final int limit) {
    // The bitwise union of all parts is at most their sum.
    mAll = new Z[limit + 1][limit + 1];
    mAll[0][0] = Z.ONE;
    for (int part = 1; part <= limit; ++part) {
      for (int n = part; n <= limit; ++n) {
        for (int mask = 0; mask <= n - part; ++mask) {
          final Z count = mAll[n - part][mask];
          if (count != null) {
            final int union = mask | part;
            final Z old = mAll[n][union];
            mAll[n][union] = old == null ? count : old.add(count);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    final int n = mConnected.size();
    if (n == mAll.length) {
      extend(2 * n - 1);
    }
    final Z[] counts = mAll[n].clone();
    Z total = n == 0 ? Z.ONE : Z.ZERO;
    for (int mask = 1; mask <= n; ++mask) {
      if (counts[mask] != null) {
        // Remove partitions in which the component containing the lowest
        // bit has proper support. The remaining parts use disjoint bits.
        final int others = mask & (mask - 1);
        for (int rest = others; rest != 0; rest = (rest - 1) & others) {
          final int first = mask ^ rest;
          for (int j = rest; j <= n - first; j += Integer.lowestOneBit(rest)) {
            final Z c = mConnected.get(n - j)[first];
            if (c != null && !c.isZero() && mAll[j][rest] != null) {
              counts[mask] = counts[mask].subtract(c.multiply(mAll[j][rest]));
            }
          }
        }
        total = total.add(counts[mask]);
      }
    }
    mConnected.add(counts);
    return total;
  }
}
