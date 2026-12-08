package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts symmetric grids whose 2 X 2 blocks sum to zero and use prescribed numbers of values.
 * @author Gregory Morse
 */
public final class SymmetricZeroSumGrid {

  private static final class State {
    private final int mTip;
    private final Z mAvailable;

    private State(final int tip, final Z available) {
      mTip = tip;
      mAvailable = available;
    }

    @Override
    public int hashCode() {
      return 31 * mAvailable.hashCode() + mTip;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mTip == other.mTip && mAvailable.equals(other.mAvailable);
    }
  }

  private static final class Link {
    private final int mTo;
    private final int mPair;
    private final Z mCompatible;

    private Link(final int to, final int pair, final Z compatible) {
      mTo = to;
      mPair = pair;
      mCompatible = compatible;
    }
  }

  private final int mBound;
  private final int mAllowed;
  private Z[] mCounts;

  /**
   * Define the permitted entries and local distinct counts.
   * @param bound absolute bound on entries
   * @param distinct allowed numbers of distinct entries in one block
   */
  public SymmetricZeroSumGrid(final int bound, final int... distinct) {
    mBound = bound;
    int allowed = 0;
    for (final int count : distinct) {
      allowed |= 1 << count;
    }
    mAllowed = allowed;
    mCounts = new Z[] {Z.ONE, Z.valueOf(2L * bound + 1)};
  }

  private boolean legal(final int a, final int b, final int c, final int d) {
    final int distinct = 1 + (a != b ? 1 : 0) + (a != c && b != c ? 1 : 0)
      + (a != d && b != d && c != d ? 1 : 0);
    return (mAllowed & 1 << distinct) != 0;
  }

  private boolean compatible(final int x, final int y, final int z, final int t, final int center) {
    return legal(x + z + center, -x - t - center, -y - z - center, y + t + center);
  }

  private static int ends(final int u, final int span) {
    return (u == 0 ? 1 : 0) | (u == span ? 2 : 0);
  }

  private void walk(final int span, final int center, final int factor, final Z[] counts) {
    final List<int[]> pairs = new ArrayList<>();
    final List<List<Link>> links = new ArrayList<>();
    for (int a = 0; a <= span; ++a) {
      links.add(new ArrayList<>());
      for (int b = a; b <= span; ++b) {
        if (compatible(a, b, a, b, center)) {
          pairs.add(new int[] {a, b});
        }
      }
    }
    if (pairs.isEmpty()) {
      return;
    }
    for (int k = 0; k < pairs.size(); ++k) {
      final int[] a = pairs.get(k);
      Z allowed = Z.ZERO;
      for (int j = 0; j < pairs.size(); ++j) {
        final int[] b = pairs.get(j);
        if (compatible(a[0], a[1], b[0], b[1], center)) {
          allowed = allowed.setBit(j);
        }
      }
      links.get(a[0]).add(new Link(a[1], k, allowed));
      if (a[0] != a[1]) {
        links.get(a[1]).add(new Link(a[0], k, allowed));
      }
    }
    final Z full = Z.ONE.shiftLeft(pairs.size()).subtract(1);
    Map<State, Z> prior = new HashMap<>();
    for (int u = 0; u <= span; ++u) {
      prior.put(new State(4 * u + ends(u, span), full), Z.ONE);
    }
    // Each next adjacent pair must be compatible with every pair already used.
    // Intersect their allowed sets; only the last value and seen extrema matter.
    for (int side = 2; side < counts.length && !prior.isEmpty(); ++side) {
      final Map<State, Z> next = new HashMap<>();
      for (final Map.Entry<State, Z> entry : prior.entrySet()) {
        final State state = entry.getKey();
        for (final Link link : links.get(state.mTip >>> 2)) {
          if (state.mAvailable.testBit(link.mPair)) {
            final int tip = 4 * link.mTo + ((state.mTip & 3) | ends(link.mTo, span));
            final Z available = state.mAvailable.and(link.mCompatible);
            next.merge(new State(tip, available), entry.getValue(), Z::add);
          }
        }
      }
      prior = next;
      Z total = Z.ZERO;
      for (final Map.Entry<State, Z> entry : prior.entrySet()) {
        if ((entry.getKey().mTip & 3) == 3) {
          total = total.add(entry.getValue());
        }
      }
      counts[side] = counts[side].add(factor == 1 ? total : total.multiply2());
    }
  }

  /**
   * Count squares of side length n + 1.
   * @param n side length less one
   * @return the number of grids
   */
  public Z square(final long n) {
    final int side = Math.toIntExact(n + 1);
    if (side >= mCounts.length) {
      final int limit = Math.max(side + 1, mCounts.length + Math.max(4, mCounts.length / 2));
      final Z[] counts = new Z[limit];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      counts[1] = mCounts[1];
      // Alternating signs turn a zero block sum into zero mixed difference.
      // A symmetric grid then has signed entries u(i) + u(j) + center, uniquely
      // normalized by min(u)=0. Its span is at most the entry bound.
      for (int span = 0; span <= mBound; ++span) {
        for (int center = -mBound; center <= -span; ++center) {
          // Negation reflects both the center and the normalized u values.
          walk(span, center, center == -span ? 1 : 2, counts);
        }
      }
      mCounts = counts;
    }
    return mCounts[side];
  }
}
