package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts rectangles with block sums twice the entry bound and no block with exactly two nonzero entries.
 * @author Gregory Morse
 */
public class BalancedBlockSupportArray extends UpperLeftTriangle {

  private static final long MASK = 0xffffL;
  private static final long GRAPH = 0xffffffffL;
  private final int mBound;

  /**
   * Define the entry bound.
   * @param bound maximum entry
   */
  public BalancedBlockSupportArray(final int bound) {
    super(1, 2, 2, -1);
    if (bound < 1 || bound > 3) {
      throw new IllegalArgumentException();
    }
    mBound = bound;
    hasRAM(true);
  }

  private int adjacency(final int a, final int b, final int width, final boolean even) {
    int graph = 0;
    final int low = even ? 0 : mBound;
    final int high = mBound - low;
    for (int x = 0; x < width; ++x) {
      for (int y = 0; y < width; ++y) {
        final int zeros = (a + x == low ? 1 : 0) + (a + y == high ? 1 : 0)
          + (b + x == high ? 1 : 0) + (b + y == low ? 1 : 0);
        if (zeros != 2) {
          graph |= 1 << (x * width + y);
        }
      }
    }
    return graph;
  }

  private static long key(final long graph, final int seen, final int last) {
    return graph | (long) seen << 32 | (long) last << 34;
  }

  private static int endpoint(final int a, final int max) {
    return (a == 0 ? 1 : 0) | (a == max ? 2 : 0);
  }

  private static Z columns(final long graph, final int size, final int length) {
    Z[] state = new Z[size];
    Arrays.fill(state, Z.ONE);
    for (int j = 1; j < length; ++j) {
      final Z[] next = new Z[size];
      Arrays.fill(next, Z.ZERO);
      final int mask = (int) (graph >>> (j % 2 == 1 ? 0 : 16) & MASK);
      for (int a = 0; a < size; ++a) {
        for (int bits = (mask >>> (a * size)) & ((1 << size) - 1); bits != 0; bits &= bits - 1) {
          final int b = Integer.numberOfTrailingZeros(bits);
          next[b] = next[b].add(state[a]);
        }
      }
      state = next;
    }
    Z count = Z.ZERO;
    for (final Z value : state) {
      count = count.add(value);
    }
    return count;
  }

  private Z count(final int rows, final int cols, final int maxRow) {
    final int width = mBound - maxRow + 1;
    final long full = (1L << (width * width)) - 1;
    final long[][] limits = new long[maxRow + 1][maxRow + 1];
    Map<Long, Z> state = new HashMap<>();
    for (int a = 0; a <= maxRow; ++a) {
      state.put(key((full << 16) | full, endpoint(a, maxRow), a), Z.ONE);
      for (int b = 0; b <= maxRow; ++b) {
        limits[a][b] = (long) adjacency(a, b, width, false) << 16 | adjacency(a, b, width, true);
      }
    }
    // Complementing a checkerboard class makes each mixed difference zero.
    // The transformed entries are a[i]+b[j], uniquely with min_i a[i]=0.
    // Each newly chosen row pair removes incompatible pairs of column labels.
    for (int i = 1; i < rows; ++i) {
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : state.entrySet()) {
        final long k = e.getKey();
        final int a = (int) (k >>> 34);
        final int seen = (int) (k >>> 32) & 3;
        for (int b = 0; b <= maxRow; ++b) {
          final long mask = limits[a][b];
          final long ordered = i % 2 == 1 ? mask : (mask >>> 16) | (mask & MASK) << 16;
          final long kept = k & ordered;
          if ((kept & MASK) != 0 && (cols == 2 || kept >>> 16 != 0)) {
            next.merge(key(kept, seen | endpoint(b, maxRow), b), e.getValue(), Z::add);
          }
        }
      }
      state = next;
    }
    final Map<Long, Z> walks = new HashMap<>();
    Z total = Z.ZERO;
    for (final Map.Entry<Long, Z> e : state.entrySet()) {
      if (((e.getKey() >>> 32) & 3) == 3) {
        final Z weight = walks.computeIfAbsent(e.getKey() & GRAPH, graph -> columns(graph, width, cols));
        total = total.add(e.getValue().multiply(weight));
      }
    }
    return total;
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int length = Math.max(rows, cols);
    if (width < 2) {
      return Z.valueOf(mBound + 1).pow((long) rows * cols);
    }
    Z total = Z.ZERO;
    for (int a = 0; a <= mBound; ++a) {
      total = total.add(count(width, length, a));
    }
    return total;
  }
}
