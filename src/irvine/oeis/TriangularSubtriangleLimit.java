package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Counts binary triangular grids with a bound on the number of ones in each subtriangle.
 * @author Gregory Morse
 */
public class TriangularSubtriangleLimit extends Sequence0 {

  /** Symmetries required of the grid. */
  public enum Symmetry {
    /** No symmetry. */
    NONE,
    /** A reflection about an altitude. */
    MIRROR,
    /** The 120 degree rotations. */
    ROTATION,
    /** Both the rotations and the reflections. */
    BOTH
  }

  private static final int[][] ORDERS = {
    {0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 0, 1}, {2, 1, 0}
  };
  private final int mSide;
  private final int mLimit;
  private final boolean mUprightOnly;
  private final Symmetry mSymmetry;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param side side of each subtriangle, shortened to the board size on smaller boards
   * @param limit largest permitted number of ones
   * @param uprightOnly whether to ignore oppositely oriented subtriangles
   * @param symmetry symmetry required of the grid
   */
  public TriangularSubtriangleLimit(final int side, final int limit, final boolean uprightOnly, final Symmetry symmetry) {
    mSide = side;
    mLimit = limit;
    mUprightOnly = uprightOnly;
    mSymmetry = symmetry;
  }

  private static int[] representative(final int x, final int y, final int z, final Symmetry symmetry) {
    if (symmetry == Symmetry.MIRROR) {
      return new int[] {Math.max(x, y), Math.min(x, y), z};
    } else if (symmetry == Symmetry.BOTH) {
      final int hi = Math.max(x, Math.max(y, z));
      final int lo = Math.min(x, Math.min(y, z));
      return new int[] {hi, x + y + z - hi - lo, lo};
    } else if (symmetry == Symmetry.ROTATION) {
      if (x > Math.max(y, z) || (x >= z && x == y)) {
        return new int[] {x, y, z};
      } else if (y > Math.max(z, x) || (y >= x && y == z)) {
        return new int[] {y, z, x};
      }
      return new int[] {z, x, y};
    }
    return new int[] {x, y, z};
  }

  private static int cell(final int n, final int x, final int y) {
    return x * n - x * (x - 1) / 2 + y;
  }

  private static boolean subset(final int[] small, final int[] large) {
    int matched = 0;
    for (final int x : large) {
      if (x == small[matched] && ++matched == small.length) {
        return true;
      }
    }
    return false;
  }

  // Upright triangles are obtained by imposing three lower bounds on barycentric coordinates.
  // Opposite windows impose upper bounds. They can extend past the board's edge;
  // the cells outside the board contribute no ones.
  private List<int[]> windows(final int n, final int side, final int[] orbits) {
    final List<int[]> windows = new ArrayList<>();
    final Set<String> seen = new HashSet<>();
    final int length = side * (side + 1) / 2;
    for (int direction = 0; direction < (mUprightOnly ? 1 : 2); ++direction) {
      final int slack = direction == 0 ? n - side : n + side - 2;
      for (int a = 0; a <= slack; ++a) {
        for (int b = 0; b <= slack - a; ++b) {
          if (direction != 0 && (a >= n || b >= n || slack - a - b >= n)) {
            continue;
          }
          final int[] window = new int[length];
          int p = 0;
          for (int i = 0; i < side; ++i) {
            for (int j = 0; j < side - i; ++j) {
              final int x = direction == 0 ? a + i : a - i;
              final int y = direction == 0 ? b + j : b - j;
              if (x >= 0 && y >= 0 && x + y < n) {
                window[p++] = orbits[cell(n, x, y)];
              }
            }
          }
          if (p > mLimit) {
            final int[] cells = Arrays.copyOf(window, p);
            Arrays.sort(cells);
            if (seen.add(Arrays.toString(cells))) {
              windows.add(cells);
            }
          }
        }
      }
    }
    windows.sort(Comparator.<int[]>comparingInt(a -> a.length).reversed());
    final List<int[]> maximal = new ArrayList<>();
    for (final int[] window : windows) {
      // Selecting the same orbit may add more than one cell to a window.
      // Multiset containment therefore eliminates a redundant bound.
      if (maximal.stream().noneMatch(w -> subset(window, w))) {
        maximal.add(window);
      }
    }
    return maximal;
  }

  private static int[] order(final List<int[]> points, final List<int[]> windows) {
    final int size = points.size();
    final Integer[] order = new Integer[size];
    Arrays.setAll(order, k -> k);
    final int[] working = new int[size];
    int[] best = null;
    double bestCost = Double.POSITIVE_INFINITY;
    for (final int[] axes : ORDERS) {
      for (final int flip : new int[] {1, -1}) {
        Arrays.sort(order, Comparator.<Integer>comparingInt(i -> flip * points.get(i)[axes[0]])
          .thenComparingInt(i -> points.get(i)[axes[1]]));
        for (int i = 0; i < size; ++i) {
          working[order[i]] = i;
        }
        final int[] activeChanges = new int[size + 1];
        for (final int[] window : windows) {
          int first = size;
          int last = -1;
          for (final int v : window) {
            first = Math.min(first, working[v]);
            last = Math.max(last, working[v]);
          }
          ++activeChanges[first + 1];
          --activeChanges[last + 1];
        }
        double cost = 0;
        int active = 0;
        for (final int change : activeChanges) {
          active += change;
          cost += Math.pow(1.25, active);
        }
        if (best == null || cost < bestCost) {
          bestCost = cost;
          best = working.clone();
        }
      }
    }
    return best;
  }

  // An orbit having more than the allowed number of cells in even one window
  // must be unoccupied. Drop it before laying out the frontier.
  private void removeForcedOrbits(final List<int[]> points, final List<int[]> windows) {
    final int[] remap = new int[points.size()];
    for (final int[] window : windows) {
      for (int first = 0; first < window.length;) {
        int last = first + 1;
        while (last < window.length && window[last] == window[first]) {
          ++last;
        }
        if (last - first > mLimit) {
          remap[window[first]] = -1;
        }
        first = last;
      }
    }
    int retained = 0;
    for (int v = 0; v < remap.length; ++v) {
      if (remap[v] >= 0) {
        remap[v] = retained;
        points.set(retained++, points.get(v));
      }
    }
    if (retained == remap.length) {
      return;
    }
    points.subList(retained, points.size()).clear();
    int kept = 0;
    for (final int[] window : windows) {
      int length = 0;
      for (final int v : window) {
        if (remap[v] >= 0) {
          window[length++] = remap[v];
        }
      }
      if (length > mLimit) {
        windows.set(kept++, Arrays.copyOf(window, length));
      }
    }
    windows.subList(kept, windows.size()).clear();
  }

  private static final class Counter {
    private static final int CACHE_LIMIT = 400000;
    private final int[][] mWindows;
    private final int[][] mWeights;
    private final int[][] mTotals;
    private final int[][][] mActive;
    private final int[][] mAvailable;
    private final int[] mCapacity;
    private final char[][] mProfiles;
    private final Map<String, Z> mCache = new LinkedHashMap<>(16, 0.75f, true);

    private Counter(final int size, final List<int[]> windows, final int[] order, final int limit) {
      mWindows = new int[size][];
      mWeights = new int[size][];
      mTotals = new int[size][];
      mActive = new int[size][][];
      mAvailable = new int[size][];
      mProfiles = new char[size][];
      mCapacity = new int[windows.size()];
      Arrays.fill(mCapacity, limit);
      for (final int[] window : windows) {
        for (int i = 0; i < window.length; ++i) {
          window[i] = order[window[i]];
        }
        Arrays.sort(window);
      }
      for (int v = 0; v < size; ++v) {
        final int[] changed = new int[windows.size()];
        final int[] weights = new int[windows.size()];
        final int[] totals = new int[windows.size()];
        final Map<String, Integer> groups = new HashMap<>();
        final List<List<Integer>> active = new ArrayList<>();
        final int[] available = new int[windows.size()];
        int changes = 0;
        int open = 0;
        for (int w = 0; w < windows.size(); ++w) {
          final int[] window = windows.get(w);
          if (window[0] < v && window[window.length - 1] >= v) {
            int cut = window.length - 1;
            while (window[cut] >= v) {
              --cut;
            }
            // Same future coefficient vector: only its smallest capacity matters.
            final String future = Arrays.toString(Arrays.copyOfRange(window, cut + 1, window.length));
            final Integer group = groups.putIfAbsent(future, open);
            if (group == null) {
              active.add(new ArrayList<>());
              active.get(open).add(w);
              available[open++] = window.length - 1 - cut;
            } else {
              active.get(group).add(w);
            }
          }
          int weight = 0;
          for (final int cell : window) {
            if (v == cell) {
              ++weight;
            }
          }
          if (weight != 0) {
            changed[changes] = w;
            weights[changes] = weight;
            int cut = window.length - 1;
            while (cut >= 0 && window[cut] >= v) {
              --cut;
            }
            totals[changes++] = window.length - 1 - cut;
          }
        }
        mWindows[v] = Arrays.copyOf(changed, changes);
        mWeights[v] = Arrays.copyOf(weights, changes);
        mTotals[v] = Arrays.copyOf(totals, changes);
        mActive[v] = new int[open][];
        for (int i = 0; i < open; ++i) {
          mActive[v][i] = active.get(i).stream().mapToInt(Integer::intValue).toArray();
        }
        mAvailable[v] = Arrays.copyOf(available, open);
        mProfiles[v] = new char[open + 2];
        mProfiles[v][0] = (char) (v >>> 16);
        mProfiles[v][1] = (char) v;
      }
    }

    private Z count(final int depth) {
      if (depth == mWindows.length) {
        return Z.ONE;
      }
      final char[] profile = mProfiles[depth];
      for (int i = 0; i < mActive[depth].length; ++i) {
        int remaining = mAvailable[depth][i];
        for (final int w : mActive[depth][i]) {
          remaining = Math.min(remaining, mCapacity[w]);
        }
        profile[i + 2] = (char) remaining;
      }
      final String key = new String(profile);
      final Z known = mCache.get(key);
      if (known != null) {
        return known;
      }
      final int[] windows = mWindows[depth];
      final int[] weights = mWeights[depth];
      Z total = count(depth + 1);
      boolean possible = true;
      boolean changes = false;
      for (int i = 0; i < windows.length; ++i) {
        final int capacity = mCapacity[windows[i]];
        if (capacity < weights[i]) {
          possible = false;
          break;
        }
        changes |= capacity < mTotals[depth][i];
      }
      if (possible && !changes) {
        total = total.shiftLeft(1);
      } else if (possible) {
        for (int i = 0; i < windows.length; ++i) {
          mCapacity[windows[i]] -= weights[i];
        }
        total = total.add(count(depth + 1));
        for (int i = 0; i < windows.length; ++i) {
          mCapacity[windows[i]] += weights[i];
        }
      }
      if (mCache.size() >= CACHE_LIMIT) {
        mCache.remove(mCache.keySet().iterator().next());
      }
      mCache.put(key, total);
      return total;
    }
  }

  // Sweep from the corners towards the center. Only orbits sharing a
  // window with an unprocessed orbit can affect subsequent decisions.
  private Z sweep(final List<int[]> points, final List<int[]> windows) {
    final int size = points.size();
    final Integer[] order = new Integer[size];
    Arrays.setAll(order, k -> k);
    Arrays.sort(order, Comparator.<Integer>comparingInt(i -> -points.get(i)[0])
      .thenComparingInt(i -> points.get(i)[2]));
    final int[] rank = new int[size];
    final int[] width = new int[size];
    final List<List<int[]>> checks = new ArrayList<>();
    for (int i = 0; i < size; ++i) {
      rank[order[i]] = i;
      checks.add(new ArrayList<>());
    }
    for (final int[] window : windows) {
      final int[] cells = Arrays.stream(window).map(i -> rank[i]).sorted().toArray();
      final int end = cells[cells.length - 1];
      if (end - cells[0] > 21) {
        return null;
      }
      for (int k = cells[0]; k < end; ++k) {
        width[k] = Math.max(width[k], k - cells[0] + 1);
      }
      // A repeated orbit contributes once per cell, not once per orbit.
      for (int k = mLimit; k < cells.length; ++k) {
        final int v = cells[k];
        if (k + 1 == cells.length || cells[k + 1] != v) {
          final int[] bits = new int[k + 1];
          for (int i = 0; i <= k; ++i) {
            bits[i] = 1 << (v - cells[i]);
          }
          checks.get(v).add(bits);
        }
      }
    }
    Z[] counts = {Z.ONE};
    for (int k = 0; k < size; ++k) {
      final Z[] next = new Z[1 << width[k]];
      for (int mask = 0; mask < counts.length; ++mask) {
        if (counts[mask] != null) {
          final int key = (mask << 1) & (next.length - 1);
          next[key] = next[key] == null ? counts[mask] : next[key].add(counts[mask]);
          if (fits(checks.get(k), (mask << 1) | 1)) {
            final int one = key | (1 & (next.length - 1));
            next[one] = next[one] == null ? counts[mask] : next[one].add(counts[mask]);
          }
        }
      }
      counts = next;
    }
    return counts[0];
  }

  private boolean fits(final List<int[]> checks, final int mask) {
    for (final int[] bits : checks) {
      int used = 0;
      for (final int bit : bits) {
        if ((mask & bit) != 0 && ++used > mLimit) {
          return false;
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (n == 0) {
      return Z.ONE;
    }
    final Map<Integer, Integer> indices = new HashMap<>();
    final List<int[]> points = new ArrayList<>();
    final int[] orbits = new int[n * (n + 1) / 2];
    for (int x = 0; x < n; ++x) {
      for (int y = 0; y < n - x; ++y) {
        final int[] p = representative(x, y, n - 1 - x - y, mSymmetry);
        final int key = cell(n, p[0], p[1]);
        final int index = indices.computeIfAbsent(key, k -> {
          points.add(p);
          return points.size() - 1;
        });
        orbits[cell(n, x, y)] = index;
      }
    }
    final int side = Math.min(n, mSide);
    if (mLimit >= side * (side + 1) / 2) {
      return Z.ONE.shiftLeft(points.size());
    }
    final List<int[]> windows = windows(n, side, orbits);
    removeForcedOrbits(points, windows);
    if (windows.isEmpty()) {
      return Z.ONE.shiftLeft(points.size());
    }
    if (mSymmetry == Symmetry.BOTH) {
      final Z result = sweep(points, windows);
      if (result != null) {
        return result;
      }
    }
    final int[] variableOrder = order(points, windows);
    if (mSymmetry == Symmetry.BOTH) {
      final Z result = SubtriangleOrbitCounter.count(windows, variableOrder, mLimit);
      if (result != null) {
        return result;
      }
    }
    if (mUprightOnly && mSymmetry == Symmetry.NONE && side * (side + 1) / 2 - mLimit <= 3) {
      final Z fast = SubtriangleDeficitCounter.count(points.size(), windows, variableOrder, mLimit);
      if (fast != null) {
        return fast;
      }
    }
    return new Counter(points.size(), windows, variableOrder, mLimit).count(0);
  }
}
