package irvine.oeis.a115;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A115040 Minimum largest of a set of n distinct positive integers such that the sum of any pair is a square.
 * @author Georg Fischer
 */
public class A115040 extends Sequence2 {

  private final int mExponent;
  private final boolean mPositive;
  private int mN = 1;

  protected A115040(final int exponent, final boolean positive) {
    mExponent = exponent;
    mPositive = positive;
  }

  /** Construct the sequence. */
  public A115040() {
    this(2, true);
  }

  private boolean extend(final List<Long> row, final int start, final long x, final long[] chosen, final int depth, final List<Long> powers) {
    if (depth == chosen.length) {
      return true;
    }
    for (int i = start; i <= row.size() - (chosen.length - depth); ++i) {
      final long z = row.get(i) - x;
      if (z >= x) {
        break;
      }
      if (!mPositive || z > 0) {
        int j = 0;
        while (j < depth && z + chosen[j] >= 0 && Collections.binarySearch(powers, z + chosen[j]) >= 0) {
          ++j;
        }
        if (j == depth) {
          chosen[depth] = z;
          if (extend(row, i + 1, x, chosen, depth + 1, powers)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  private long search(final long limit) {
    final List<Long> values = new ArrayList<>();
    final Map<Long, List<Long>> rows = new HashMap<>();
    // For the two largest members x < y, every other member z yields
    // two powers x + z and y + z with the same difference y - x.
    for (long r = mPositive ? 1 : 0; ; ++r) {
      final long p = mExponent == 2 ? r * r : r * r * r;
      if (p >= 2L * limit) {
        break;
      }
      for (final long q : values) {
        if (p - q < limit) {
          rows.computeIfAbsent(p - q, k -> new ArrayList<>()).add(q);
        }
      }
      values.add(p);
    }
    final long[] chosen = new long[mN - 2];
    long best = limit;
    for (final Map.Entry<Long, List<Long>> entry : rows.entrySet()) {
      final long gap = entry.getKey();
      final List<Long> row = entry.getValue();
      if (row.size() >= chosen.length) {
        for (final long sum : values) {
          if (sum + gap >= 2L * best) {
            break;
          }
          if (sum > gap && ((sum - gap) & 1) == 0) {
            final long x = (sum - gap) / 2;
            if (extend(row, 0, x, chosen, 0, values)) {
              best = x + gap;
              break;
            }
          }
        }
      }
    }
    return best;
  }

  @Override
  public Z next() {
    if (++mN == 2) {
      // The least possible pair is (1, 3) or (-1, 1), respectively.
      return mPositive ? Z.THREE : Z.ONE;
    }
    for (long limit = 16; ; limit = Math.multiplyExact(limit, 4)) {
      final long best = search(limit);
      if (best < limit) {
        return Z.valueOf(best);
      }
    }
  }
}
