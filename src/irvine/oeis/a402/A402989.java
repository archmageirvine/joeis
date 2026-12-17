package irvine.oeis.a402;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402989 Least common denominator of the probabilities of the number of piles after n moves from one pile of two counters, where each move adds a counter to the pile of a uniformly chosen counter and splits any resulting pile of four into two pairs.
 * @author Sean A. Irvine
 */
public class A402989 extends Sequence0 {

  // After Alper Ferudun

  private Map<Long, Z> mRow = new HashMap<>();

  private static long key(final int pairs, final int triples) {
    return ((long) pairs << 32) | (triples & 0xffffffffL);
  }

  private static int pairs(final long key) {
    return (int) (key >>> 32);
  }

  private static int triples(final long key) {
    return (int) key;
  }

  private void advance() {
    final Map<Long, Z> next = new HashMap<>();
    for (final Map.Entry<Long, Z> entry : mRow.entrySet()) {
      final int p = pairs(entry.getKey());
      final int t = triples(entry.getKey());
      final Z histories = entry.getValue();
      if (p > 0) {
        final long k = key(p - 1, t + 1);
        final Z v = histories.multiply(2L * p);
        next.merge(k, v, Z::add);
      }
      if (t > 0) {
        final long k = key(p + 2, t - 1);
        final Z v = histories.multiply(3L * t);
        next.merge(k, v, Z::add);
      }
    }

    // Normalize the new row by its GCD
    Z gcd = Z.ZERO;
    for (final Z v : next.values()) {
      gcd = gcd.isZero() ? v : gcd.gcd(v);
      if (Z.ONE.equals(gcd)) {
        break;
      }
    }

    if (!Z.ONE.equals(gcd) && !gcd.isZero()) {
      for (final Map.Entry<Long, Z> entry : next.entrySet()) {
        entry.setValue(entry.getValue().divide(gcd));
      }
    }

    mRow = next;
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      mRow.put(key(1, 0), Z.ONE);
    }
    Z sum = Z.ZERO;
    for (final Z v : mRow.values()) {
      sum = sum.add(v);
    }
    advance();
    return sum;
  }
}
