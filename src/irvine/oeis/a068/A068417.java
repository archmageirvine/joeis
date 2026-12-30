package irvine.oeis.a068;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A068417 Number of partitionings of n X n checkerboard into three edgewise-connected sets.
 * @author Gregory Morse
 */
public class A068417 extends Sequence1 {

  private final boolean mUseCache;
  private int mN = 0;

  /** Construct the sequence. */
  public A068417() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow boards
   */
  public A068417(final boolean useCache) {
    mUseCache = useCache;
  }

  // The first character counts completed regions. Each frontier cell
  // records its component and, in the low two bits, its region.
  private static void extend(final Map<String, Z> next, final String s, final int pos, final Z ways) {
    final int up = s.charAt(pos);
    final int left = pos == 1 ? 0 : s.charAt(pos - 1);
    int active = 0;
    boolean last = up != 0;
    boolean split = false;
    for (int k = 1; k < s.length(); ++k) {
      final int x = s.charAt(k);
      active = Math.max(active, x & 3);
      if (k != pos && up == x) {
        last = false;
      }
      if (x != up && (x & 3) == (up & 3)) {
        split = true;
      }
    }
    for (int c = 1; c <= Math.min(active + 1, 3 - s.charAt(0)); ++c) {
      final boolean above = (up & 3) == c;
      if (!above && last && split) {
        continue; // A stranded component can never rejoin its region.
      }
      final int cell = above ? up : (left & 3) == c ? left : c;
      final char[] row = new char[s.length()];
      row[0] = (char) (s.charAt(0) + (!above && last ? 1 : 0));
      final int[] colors = new int[4];
      final char[] labels = new char[4 * s.length()];
      int used = 0;
      for (int k = 1; k < row.length; ++k) {
        final int old = s.charAt(k);
        final int x = k == pos || (old == left && (left & 3) == c) ? cell : old;
        if (x != 0) {
          if (labels[x] == 0) {
            if (colors[x & 3] == 0) {
              colors[x & 3] = ++used;
            }
            labels[x] = (char) (4 * k + colors[x & 3]);
          }
          row[k] = labels[x];
        }
      }
      next.merge(new String(row), ways, Z::add);
    }
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (mUseCache && n == 10) {
      return new Z("593301237469990370097");
    }
    Map<String, Z> counts = new HashMap<>();
    counts.put(new String(new char[n + 1]), Z.ONE);
    for (int i = 0; i < n * n; ++i) {
      final int pos = i % n + 1;
      final Map<String, Z> next = new HashMap<>();
      counts.forEach((s, v) -> extend(next, s, pos, v));
      counts = next;
    }
    Z total = Z.ZERO;
    for (final Map.Entry<String, Z> e : counts.entrySet()) {
      final String s = e.getKey();
      int seen = 0;
      int parts = s.charAt(0);
      for (int k = 1; k <= n; ++k) {
        final int label = s.charAt(k);
        if (label / 4 == k) {
          final int bit = 1 << (label & 3);
          if ((seen & bit) != 0) {
            parts = -1;
            break;
          }
          seen |= bit;
          ++parts;
        }
      }
      if (parts == 3) {
        total = total.add(e.getValue());
      }
    }
    return total;
  }
}
