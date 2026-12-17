package irvine.oeis.array;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Distinct occupancy arrays with at most two pieces at each destination.
 * Each piece may stay put or move to an allowed neighbor.
 * @author Gregory Morse
 */
public class BoundedGridOccupancies extends UpperLeftTriangle {

  private final boolean mVertical;
  private final boolean mAntidiagonal;

  /**
   * Construct the array with horizontal moves and optional additional directions.
   * @param vertical allow vertical moves
   * @param antidiagonal allow antidiagonal moves
   */
  protected BoundedGridOccupancies(final boolean vertical, final boolean antidiagonal) {
    super(1);
    mVertical = vertical;
    mAntidiagonal = antidiagonal;
    hasRAM(true);
  }

  // Swapping an unused source for one with a superset of its remaining
  // destinations preserves every completion. Break ties by source bit.
  private int[] replacements(final BitSet[] future) {
    final int[] swaps = new int[future.length];
    for (int i = 0; i < future.length; ++i) {
      if (future[i] != null && !future[i].isEmpty()) {
        for (int j = 0; j < future.length; ++j) {
          if (future[j] != null && (j > i || future[j].cardinality() > future[i].cardinality())) {
            final BitSet diff = (BitSet) future[i].clone();
            diff.andNot(future[j]);
            if (diff.isEmpty()) {
              swaps[i] |= 1 << j;
            }
          }
        }
      }
    }
    return swaps;
  }

  private boolean dominated(final BitSet group, final int mask, final int[] swaps) {
    for (int m = mask; m != 0; m &= m - 1) {
      final int i = Integer.numberOfTrailingZeros(m);
      for (int choices = swaps[i] & ~mask; choices != 0; choices &= choices - 1) {
        if (group.get((mask ^ (1 << i)) | Integer.lowestOneBit(choices))) {
          return true;
        }
      }
    }
    return false;
  }

  // Group all matchings giving the same occupancy prefix into a single
  // set of unused-source masks. A source must be used by its last target.
  private Map<BitSet, Z> advance(final Map<BitSet, Z> counts, final int start, final int end, final int neighbors, final int[] swaps) {
    final Map<BitSet, Z> next = new HashMap<>();
    for (final Map.Entry<BitSet, Z> e : counts.entrySet()) {
      final BitSet[] groups = {new BitSet(), new BitSet(), new BitSet()};
      final BitSet masks = e.getKey();
      for (int b = masks.nextSetBit(0); b >= 0; b = masks.nextSetBit(b + 1)) {
        final int available = b | start;
        final int required = available & end;
        final int choices = available & neighbors & ~end;
        for (int s = choices; ; s = (s - 1) & choices) {
          final int used = s | required;
          final int total = Integer.bitCount(used);
          if (total <= 2) {
            groups[total].set(available ^ used);
          }
          if (s == 0) {
            break;
          }
        }
      }
      for (final BitSet group : groups) {
        if (!group.isEmpty()) {
          for (int b = group.nextSetBit(0); b >= 0; b = group.nextSetBit(b + 1)) {
            if (dominated(group, b, swaps)) {
              group.clear(b);
            }
          }
          next.merge(group, e.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  private int[] adjacent(final int i, final int k, final int size) {
    final int c = i % k;
    return new int[] {i, c > 0 ? i - 1 : i, c + 1 < k ? i + 1 : i,
      mVertical && i >= k ? i - k : i, mVertical && i + k < size ? i + k : i,
      mAntidiagonal && c > 0 && i + k < size ? i + k - 1 : i,
      mAntidiagonal && c + 1 < k && i >= k ? i - k + 1 : i};
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (mVertical && n < k) {
      return matrixElement(k, n);
    }
    // Without vertical steps every nontrivial move changes 2*r+c by one.
    // Otherwise use row order. Allocate bits only for live sources.
    final int size = Math.multiplyExact(n, k);
    final int[] order = new int[size];
    final int[] cell = new int[size];
    if (mVertical) {
      for (int i = 0; i < size; ++i) {
        cell[i] = i;
        order[i] = i;
      }
    } else {
      int pos = 0;
      for (int t = 0; t <= 2 * (n - 1) + k - 1; ++t) {
        for (int r = Math.min(t / 2, n - 1); r >= 0 && t - 2 * r < k; --r) {
          cell[pos] = r * k + t - 2 * r;
          order[cell[pos]] = pos;
          ++pos;
        }
      }
    }
    final int[] end = new int[size];
    final int[] bits = new int[size];
    final BitSet[] future = new BitSet[31];
    int active = 0;
    Map<BitSet, Z> counts = new HashMap<>();
    final BitSet initial = new BitSet();
    initial.set(0);
    counts.put(initial, Z.ONE);
    for (int t = 0; t < size; ++t) {
      int start = 0;
      int neighbors = 0;
      for (final int i : adjacent(cell[t], k, size)) {
        if (bits[i] == 0) {
          final int bit = Integer.lowestOneBit(~active);
          if (bit <= 0) {
            throw new UnsupportedOperationException();
          }
          bits[i] = bit;
          start |= bit;
          active |= bit;
          final BitSet targets = new BitSet();
          future[Integer.numberOfTrailingZeros(bit)] = targets;
          int last = t;
          for (final int j : adjacent(i, k, size)) {
            last = Math.max(last, order[j]);
            if (order[j] > t) {
              targets.set(order[j]);
            }
          }
          end[last] |= bit;
        }
        future[Integer.numberOfTrailingZeros(bits[i])].clear(t);
        neighbors |= bits[i];
      }
      counts = advance(counts, start, end[t], neighbors, replacements(future));
      active &= ~end[t];
    }
    return counts.get(initial);
  }
}
