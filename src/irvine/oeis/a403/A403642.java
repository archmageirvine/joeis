package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403642 Number of primitive 3 X 3 magic squares of nine distinct positive integers with central entry A403641(n)^2, exactly six square entries and two complete lines of squares through the center, up to rotation and reflection.
 * @author Sean A. Irvine
 */
public class A403642 extends Sequence1 {

  // After Edward Schmidt

  private long mQ = 1;

  /**
   * Test whether q belongs to the sequence.
   * @param q candidate
   * @return true if q belongs to the sequence
   */
  private int count(final long q) {
    final long c = q * q;
    final List<Long> ds = new ArrayList<>();
    // Generate all D corresponding to q = k*(x*x+y*y).
    final long xmax = Functions.SQRT.l(q);
    for (long x = 2; x <= xmax; ++x) {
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
    final HashSet<String> grids = new HashSet<>();
    // Examine pairs of D values.
    for (int i = 0; i < ds.size(); ++i) {
      final long d0 = ds.get(i);
      for (int j = i + 1; j < ds.size(); ++j) {
        final long e0 = ds.get(j);
        if (Functions.GCD.l(c, d0, e0) != 1) {
          continue;
        }

        // Six possible placements of the two progressions.
        final long[][] pairs = {
          {d0, e0},
          {(d0 + e0) / 2, (e0 - d0) / 2},
          {d0, e0 - d0},
          {d0, d0 + e0},
          {e0, e0 - d0},
          {e0, d0 + e0}
        };

        for (final long[] pair : pairs) {
          final long d = Math.min(pair[0], pair[1]);
          final long e = Math.max(pair[0], pair[1]);
          if (d == e || e == 2 * d || d + e >= c) {
            continue;
          }

          // Check the remaining squares.
          int count = 0;
          final long[] ts = {d, e, d + e, e - d};
          for (final long t : ts) {
            if (t != d0 && t != e0) {
              if (Predicates.SQUARE.is(c - t)) {
                ++count;
              }
              if (Predicates.SQUARE.is(c + t)) {
                ++count;
              }
            }
          }
          if (count == 1) {
            grids.add(d + "," + e);
          }
        }
      }
    }
    return grids.size();
  }

  @Override
  public Z next() {
    while (true) {
      final long q = mQ;
      mQ += 2;
      final int cnt = count(q);
      if (cnt != 0) {
        return Z.valueOf(cnt);
      }
    }
  }
}
