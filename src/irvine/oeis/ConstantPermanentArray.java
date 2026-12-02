package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;

/**
 * Counts grids whose adjacent 2 by 2 blocks all have the same positive permanent.
 * @author Gregory Morse
 */
public class ConstantPermanentArray extends UpperLeftTriangle {
  private final int mAlphabet;
  private final long[][] mFollowers;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array of rectangular grid counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of allowed digits starting at zero
   */
  public ConstantPermanentArray(final int offset, final int row, final int col, final int alphabet) {
    super(offset, row, col, -1);
    if (alphabet < 2 || alphabet > 8) {
      throw new IllegalArgumentException("Expected 2 to 8 digits");
    }
    mAlphabet = alphabet;
    final int max = alphabet - 1;
    final int types = alphabet * alphabet;
    mFollowers = new long[2 * max * max + 1][types];
    for (int u = 0; u < types; ++u) {
      for (int v = 0; v < types; ++v) {
        final int p = (u / alphabet) * (v % alphabet) + (u % alphabet) * (v / alphabet);
        if (p > 0) {
          mFollowers[p][u] |= 1L << v;
        }
      }
    }
    hasRAM(true);
  }

  private final class Transfer {
    private final long[] mNext;
    private final DynamicIntArray mFrom = new DynamicIntArray();
    private final DynamicIntArray mTo = new DynamicIntArray();
    private int mEdges = 0;
    private Z[] mCounts;

    private Transfer(final int width, final long[] next) {
      mNext = next;
      final Map<Long, Integer> rows = new HashMap<>();
      for (int u = 0; u < next.length; ++u) {
        if (next[u] != 0) {
          extend(rows, width - 1, u, u / mAlphabet, u % mAlphabet);
        }
      }
      mCounts = new Z[rows.size()];
      Arrays.fill(mCounts, Z.ONE);
    }

    private void extend(final Map<Long, Integer> rows, final int remaining, final int u,
                        final long top, final long bottom) {
      if (remaining == 0) {
        mFrom.set(mEdges, rows.computeIfAbsent(top, r -> rows.size()));
        mTo.set(mEdges++, rows.computeIfAbsent(bottom, r -> rows.size()));
      } else {
        // A pair of adjacent rows is a walk of vertical digit pairs.
        final long a = Math.multiplyExact(top, mAlphabet);
        final long b = Math.multiplyExact(bottom, mAlphabet);
        for (long f = mNext[u]; f != 0; f &= f - 1) {
          final int v = Long.numberOfTrailingZeros(f);
          extend(rows, remaining - 1, v, Math.addExact(a, v / mAlphabet), Math.addExact(b, v % mAlphabet));
        }
      }
    }

    private Z advance() {
      final Z[] next = new Z[mCounts.length];
      for (int edge = 0; edge < mEdges; ++edge) {
        final Z value = mCounts[mFrom.get(edge)];
        if (value != null) {
          final int k = mTo.get(edge);
          next[k] = next[k] == null ? value : next[k].add(value);
        }
      }
      mCounts = next;
      Z total = Z.ZERO;
      for (final Z value : next) {
        if (value != null) {
          total = total.add(value);
        }
      }
      return total;
    }
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final List<Transfer> mTransfers = new ArrayList<>();
    private int mHeight = 0;

    private Strip(final int width) {
      super(1);
      mWidth = width;
    }

    @Override
    protected Z computeNext() {
      if (++mHeight == 1) {
        return Z.valueOf(mAlphabet).pow(mWidth);
      }
      if (mHeight == 2) {
        for (int p = 1; p < mFollowers.length; ++p) {
          final Transfer transfer = new Transfer(mWidth, mFollowers[p]);
          if (transfer.mEdges != 0) {
            mTransfers.add(transfer);
          }
        }
      }
      Z total = Z.ZERO;
      for (final Transfer transfer : mTransfers) {
        total = total.add(transfer.advance());
      }
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final int height = Math.max(n, k);
    return width < 2 ? Z.valueOf(mAlphabet).pow((long) n * k)
      : mStrips.computeIfAbsent(width, Strip::new).a(height);
  }
}
