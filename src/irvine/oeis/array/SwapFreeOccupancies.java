package irvine.oeis.array;

import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.LongStream;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Distinct occupancies when every piece moves to a neighbor and no pair swaps.
 * @author Gregory Morse
 */
public class SwapFreeOccupancies extends UpperLeftTriangle {

  private final boolean mVertical;
  private final boolean mDiagonal;
  private final boolean mAntidiagonal;
  private final int mLimit;

  /**
   * Horizontal moves are always allowed.
   * @param vertical allow vertical moves
   * @param diagonal allow diagonal moves
   * @param antidiagonal allow antidiagonal moves
   * @param limit maximum occupancy
   */
  public SwapFreeOccupancies(final boolean vertical, final boolean diagonal, final boolean antidiagonal, final int limit) {
    super(1);
    hasRAM(true);
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
    mLimit = limit;
  }

  // Four bits per cell: incoming count and a flag for an outgoing edge.
  // Choose the outgoing edge first and exclude its endpoint as a source.
  private void extend(final List<LongStream.Builder> groups, final long state, final long edges) {
    final int count = (int) (state & 7);
    for (long out = (state & 8) == 0 ? edges : 1; out != 0; out &= out - 1) {
      final long dest = Long.lowestOneBit(out) & edges;
      if (dest != 0 && ((state >>> Long.numberOfTrailingZeros(dest)) & 7) >= mLimit) {
        continue;
      }
      final long available = ((edges ^ dest) << 3) & ~state;
      long in = available;
      while (true) {
        final int occupancy = count + Long.bitCount(in);
        if (occupancy <= mLimit) {
          groups.get(occupancy).add(((state + dest) | in) >>> 4);
        }
        if (in == 0) {
          break;
        }
        in = (in - 1) & available;
      }
    }
  }

  // Each occupancy prefix determines a set of possible boundary states.
  // Combine equal sets, not individual realizations of the same prefix.
  private Map<LongBuffer, Z> step(final Map<LongBuffer, Z> current, final long edges) {
    final Map<LongBuffer, Z> next = new HashMap<>();
    for (final Map.Entry<LongBuffer, Z> e : current.entrySet()) {
      final List<LongStream.Builder> groups = new ArrayList<>();
      for (int j = 0; j <= mLimit; ++j) {
        groups.add(LongStream.builder());
      }
      for (final long state : e.getKey().array()) {
        extend(groups, state, edges);
      }
      // Keep only a sorted primitive array per set of possible boundaries.
      for (final LongStream.Builder group : groups) {
        final long[] states = group.build().toArray();
        if (states.length > 0) {
          Arrays.sort(states);
          int size = 1;
          for (int j = 1; j < states.length; ++j) {
            if (states[j] != states[size - 1]) {
              states[size++] = states[j];
            }
          }
          next.merge(LongBuffer.wrap(size == states.length ? states : Arrays.copyOf(states, size)), e.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  private void edge(final long[] edges, final int i, final int j) {
    final int distance = Math.abs(i - j);
    if (distance >= 16) {
      throw new UnsupportedOperationException();
    }
    edges[Math.min(i, j)] |= 1L << (4 * distance);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int[] index = new int[n * k];
    if (!mVertical && !mDiagonal && k <= 2 * n) {
      // Both horizontal and antidiagonal moves change 2r+c by one.
      int pos = 0;
      for (int t = 0; t < 2 * n + k; ++t) {
        for (int r = Math.min(t / 2, n - 1); r >= 0 && t - 2 * r < k; --r) {
          index[r * k + t - 2 * r] = pos++;
        }
      }
    } else {
      for (int i = 0; i < index.length; ++i) {
        index[i] = n >= k ? i : (i % k) * n + i / k;
      }
    }
    final long[] edges = new long[index.length];
    for (int i = 0; i < index.length; ++i) {
      if (i % k + 1 < k) {
        edge(edges, index[i], index[i + 1]);
      }
      if (i + k < index.length) {
        if (mVertical) {
          edge(edges, index[i], index[i + k]);
        }
        if (mDiagonal && i % k + 1 < k) {
          edge(edges, index[i], index[i + k + 1]);
        }
        if (mAntidiagonal && i % k > 0) {
          edge(edges, index[i], index[i + k - 1]);
        }
      }
    }
    Map<LongBuffer, Z> current = Map.of(LongBuffer.allocate(1), Z.ONE);
    for (final long mask : edges) {
      current = step(current, mask);
    }
    return current.getOrDefault(LongBuffer.allocate(1), Z.ZERO);
  }
}
