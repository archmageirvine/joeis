package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Count symmetric triangular grids by retaining the occupied orbits of unfinished windows.
 * @author Gregory Morse
 */
final class SubtriangleOrbitCounter {

  private SubtriangleOrbitCounter() { }

  private static final class Bound {
    private final long[] mMasks;
    private final int mLimit;

    private Bound(final int[] cells, final int end, final int limit) {
      mLimit = limit;
      // Repeated visits to an orbit occupy successive masks.
      final long[] masks = new long[end];
      int used = 0;
      for (int k = 0; k < end; ++k) {
        final long bit = 1L << (cells[end] - cells[k] - 1);
        int j = 0;
        while ((masks[j] & bit) != 0) {
          ++j;
        }
        masks[j] |= bit;
        used = Math.max(used, j + 1);
      }
      mMasks = Arrays.copyOf(masks, used);
    }

    private boolean allows(final long state) {
      int weight = 0;
      for (final long mask : mMasks) {
        weight += Long.bitCount(mask & state);
      }
      return weight <= mLimit;
    }
  }

  static Z count(final List<int[]> windows, final int[] order, final int limit) {
    final List<List<Bound>> bounds = new ArrayList<>();
    final long[] live = new long[order.length];
    for (int k = 0; k < order.length; ++k) {
      bounds.add(new ArrayList<>());
    }
    for (final int[] window : windows) {
      final int[] cells = Arrays.stream(window).map(v -> order[v]).sorted().toArray();
      final int last = cells[cells.length - 1];
      if (last - cells[0] > Long.SIZE) {
        return null;
      }
      for (int i = 0; i < cells.length;) {
        final int cell = cells[i];
        for (int k = cell; k < last; ++k) {
          live[k] |= 1L << (k - cell);
        }
        int end = i + 1;
        while (end < cells.length && cells[end] == cell) {
          ++end;
        }
        if (end > limit) {
          bounds.get(cell).add(new Bound(cells, i, limit - (end - i)));
        }
        i = end;
      }
    }
    Map<Long, Z> counts = Map.of(0L, Z.ONE);
    for (int k = 0; k < order.length; ++k) {
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> entry : counts.entrySet()) {
        final long state = entry.getKey();
        final long shifted = state << 1;
        next.merge(shifted & live[k], entry.getValue(), Z::add);
        boolean allowed = true;
        for (final Bound bound : bounds.get(k)) {
          if (!bound.allows(state)) {
            allowed = false;
            break;
          }
        }
        if (allowed) {
          next.merge((shifted | 1) & live[k], entry.getValue(), Z::add);
        }
      }
      if (next.size() > 900000) {
        return null;
      }
      counts = next;
    }
    return counts.get(0L);
  }
}
