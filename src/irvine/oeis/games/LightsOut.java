package irvine.oeis.games;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.oeis.FiniteSequence;

/**
 * Minimum press counts for binary Lights Out.
 * @author Gregory Morse
 */
public class LightsOut extends FiniteSequence {

  // On the cube use square centers on the six planes at +/-3. Adjacent
  // centers have squared distance 4 within a face, 2 across a fold.
  private static List<int[]> centers(final boolean cube) {
    final List<int[]> cells = new ArrayList<>();
    if (cube) {
      for (int face = 0; face < 6; ++face) {
        for (int i = -2; i <= 2; i += 2) {
          for (int j = -2; j <= 2; j += 2) {
            final int[] point = new int[3];
            point[face % 3] = face < 3 ? -3 : 3;
            point[(face + 1) % 3] = i;
            point[(face + 2) % 3] = j;
            cells.add(point);
          }
        }
      }
    } else {
      for (int i = 0; i < 25; ++i) {
        cells.add(new int[] {2 * (i / 5), 2 * (i % 5), 0});
      }
    }
    return cells;
  }

  // Eliminate the lamp masks, carrying the press vectors along. Each
  // dependence doubles the subgroup of press sets leaving all lights off.
  private static List<Long> kernel(final List<int[]> cells) {
    final List<Long> zero = new ArrayList<>();
    zero.add(0L);
    final long[] masks = new long[cells.size()];
    final long[] presses = new long[cells.size()];
    for (int i = 0; i < cells.size(); ++i) {
      long mask = 0;
      for (int j = 0; j < cells.size(); ++j) {
        int d = 0;
        for (int k = 0; k < 3; ++k) {
          final int diff = cells.get(i)[k] - cells.get(j)[k];
          d += diff * diff;
        }
        if (d <= 4) {
          mask |= 1L << j;
        }
      }
      long press = 1L << i;
      while (mask != 0) {
        final int bit = Long.numberOfTrailingZeros(mask);
        if (masks[bit] == 0) {
          masks[bit] = mask;
          presses[bit] = press;
          break;
        }
        mask ^= masks[bit];
        press ^= presses[bit];
      }
      if (mask == 0) {
        for (int j = zero.size() - 1; j >= 0; --j) {
          zero.add(zero.get(j) ^ press);
        }
      }
    }
    return zero;
  }

  // Split into two sets of buttons. Kernel elements differing by a move
  // supported on just one side can be minimized independently on that side.
  private static Map<int[], Long> profiles(final Map<Long, Long> groups, final List<Long> zero, final long side) {
    final List<Long> local = new ArrayList<>();
    final List<Long> reps = new ArrayList<>();
    reps.add(0L);
    for (final long z : zero) {
      final long part = z & side;
      final long other = z ^ part;
      if (other == 0) {
        local.add(z);
      }
      if (!zero.contains(part) && !zero.contains(other)) {
        boolean fresh = true;
        for (final long r : reps) {
          if (zero.contains((r ^ z) & side)) {
            fresh = false;
            break;
          }
        }
        if (fresh) {
          reps.add(z);
        }
      }
    }
    final long[] moves = new long[reps.size() * local.size()];
    int k = 0;
    for (final long r : reps) {
      for (final long l : local) {
        moves[k++] = (r ^ l) & side;
      }
    }
    final Map<int[], Long> dist = new TreeMap<>(Arrays::compare);
    enumerate(groups, side, moves, new int[reps.size()], 0, 1, dist);
    return dist;
  }

  // Buttons with identical kernel columns are complemented together.
  // Choose only their population, weighted by its binomial multiplicity.
  private static void enumerate(final Map<Long, Long> groups, final long side, final long[] moves, final int[] cost,
                                final long press, final long ways, final Map<int[], Long> dist) {
    if (side == 0) {
      Arrays.fill(cost, Integer.MAX_VALUE);
      for (int i = 0; i < moves.length; ++i) {
        final int j = i / (moves.length / cost.length);
        cost[j] = Math.min(cost[j], Long.bitCount(press ^ moves[i]));
      }
      dist.merge(cost.clone(), ways, Long::sum);
    } else {
      final long group = groups.get(Long.lowestOneBit(side));
      long mask = 0;
      final int n = Long.bitCount(group);
      long mult = ways;
      for (int i = 0; i <= n; ++i) {
        enumerate(groups, side ^ group, moves, cost, press | mask, mult, dist);
        mask |= Long.lowestOneBit(group ^ mask);
        mult = mult * (n - i) / (i + 1);
      }
    }
  }

  private static long[] distances(final int n, final List<Long> zero) {
    final Map<Long, Long> groups = new HashMap<>();
    long left = 0;
    for (int i = 0; i < n; ++i) {
      final long bit = 1L << i;
      long group = (1L << n) - 1;
      for (final long z : zero) {
        group &= (z & bit) == 0 ? ~z : z;
      }
      groups.put(bit, group);
      // The twelve pairs on the cube form one side; for the square
      // choose the group of four.
      if (Long.bitCount(group) == (n == 54 ? 2 : 4)) {
        left |= bit;
      }
    }
    final Map<int[], Long> a = profiles(groups, zero, left);
    final Map<int[], Long> b = profiles(groups, zero, ((1L << n) - 1) ^ left);
    final long[] counts = new long[n + 1];
    for (final Map.Entry<int[], Long> x : a.entrySet()) {
      for (final Map.Entry<int[], Long> y : b.entrySet()) {
        int min = n;
        for (int j = 0; j < x.getKey().length; ++j) {
          min = Math.min(min, x.getKey()[j] + y.getKey()[j]);
        }
        counts[min] += x.getValue() * y.getValue();
      }
    }
    return counts;
  }

  private static long[] distribution(final boolean cube) {
    final List<int[]> cells = centers(cube);
    final List<Long> zero = kernel(cells);
    final long[] counts = distances(cells.size(), zero);
    int end = 0;
    for (int i = 0; i < counts.length; ++i) {
      counts[i] /= zero.size();
      if (counts[i] != 0) {
        end = i + 1;
      }
    }
    return Arrays.copyOf(counts, end);
  }

  /** Construct the distribution by minimum presses. */
  protected LightsOut(final boolean cube) {
    super(0, FINITE, distribution(cube));
  }
}
