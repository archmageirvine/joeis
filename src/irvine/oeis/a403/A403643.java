package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403643 Number of unordered pairs of distinct increasing arithmetic progressions of three squares with middle term A403641(n)^2 that occur on two lines through the center of a magic square counted by A403642(n).
 * @author Sean A. Irvine
 */
public class A403643 extends Sequence0 {

  private long mQ = 1;

  /**
   * Count valid original pairs for q.
   * @param q candidate
   * @return number of pairs
   */
  private long count(final long q) {
    final long c = q * q;
    final List<Long> ds = new ArrayList<>();
    // Generate the possible D values.
    for (long x = 2, xmax = Functions.SQRT.l(q); x <= xmax; ++x) {
      for (long y = 1; y < x; ++y) {
        final long h = x * x + y * y;
        if (h > q) {
          break;
        }
        if (((x + y) & 1) == 0 || Functions.GCD.l(x, y) != 1 || q % h != 0) {
          continue;
        }
        final long k = q / h;
        if ((k & 1) == 0) {
          continue;
        }
        final long w = 4 * x * y * (x * x - y * y);
        ds.add(k * k * w);
      }
    }

    if (ds.size() < 2) {
      return 0;
    }
    Collections.sort(ds);

    // Store the original (D,E) pairs, not the transformed pairs.
    final Set<String> pairs = new HashSet<>();
    for (int i = 0; i < ds.size(); ++i) {
      final long d0 = ds.get(i);
      for (int j = i + 1; j < ds.size(); ++j) {
        final long e0 = ds.get(j);
        if (Functions.GCD.l(c, d0, e0) != 1) {
          continue;
        }
        // Six possible placements.
        final long[][] placements = {
          {d0, e0},
          {(d0 + e0) / 2, (e0 - d0) / 2},
          {d0, e0 - d0},
          {d0, d0 + e0},
          {e0, e0 - d0},
          {e0, d0 + e0}
        };
        for (final long[] placement : placements) {
          final long d = Math.min(placement[0], placement[1]);
          final long e = Math.max(placement[0], placement[1]);
          if (d == e || e == 2 * d || d + e >= c) {
            continue;
          }
          int squareCount = 0;
          final long[] ts = {d, e, d + e, e - d};
          for (final long t : ts) {
            if (t != d0 && t != e0) {
              if (Predicates.SQUARE.is(c - t)) {
                ++squareCount;
              }
              if (Predicates.SQUARE.is(c + t)) {
                ++squareCount;
              }
            }
          }
          if (squareCount == 1) {
            pairs.add(d0 + "," + e0);
            break;
          }
        }
      }
    }

    return pairs.size();
  }

  @Override
  public Z next() {
    while (true) {
      final long q = mQ;
      mQ += 2;
      final long result = count(q);
      if (result != 0) {
        return Z.valueOf(result);
      }
    }
  }
}
