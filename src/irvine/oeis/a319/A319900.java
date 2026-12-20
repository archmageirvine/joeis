package irvine.oeis.a319;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A319900 a(n) is the number of distinct ways to arrange n copies of each of the numbers 1 through n^2 inside a fixed n X n X n cube, provided that no number appears twice in the same left-right plane, front-back plane, or top-bottom plane.
 * @author Georg Fischer
 */
public class A319900 extends Sequence1 {

  private int mN = 0;
  private int mArea;
  private int mMask;
  private long[][] mLines;
  private final List<List<char[]>> mSymmetry = new ArrayList<>();
  private final Map<Long, Long> mCounts = new HashMap<>();

  // A symbol occupies one cell in each layer, row and column.
  private void prepare() {
    final int f = Functions.FACTORIAL.i(mN - 1);
    mLines = new long[mArea][f * f];
    final int[] sizes = new int[mArea];
    mSymmetry.clear();
    for (int i = 0; i < mArea; ++i) {
      mSymmetry.add(new ArrayList<>());
    }
    final Permutation rows = new Permutation(mN);
    int[] r;
    while ((r = rows.next()) != null) {
      final Permutation cols = new Permutation(mN);
      int[] c;
      while ((c = cols.next()) != null) {
        // Transform a layer one byte at a time.
        final char[] image = new char[512];
        for (int a = 1; a < 256; ++a) {
          final int j = Integer.numberOfTrailingZeros(a);
          for (int h = 0; h < mArea; h += 8) {
            if (j + h < mArea) {
              final int base = h == 0 ? 0 : 256;
              image[base + a] = (char) (image[base + (a & (a - 1))] | (1 << (r[(j + h) / mN] * mN + c[(j + h) % mN])));
            }
          }
        }
        for (int i = 0; i < mArea; ++i) {
          final int first = (1 << i) - 1;
          if (transform(image, first) == first) {
            mSymmetry.get(i).add(image);
          }
        }
        long line = 0;
        for (int i = 0; i < mN; ++i) {
          line |= 1L << (i * mArea + r[i] * mN + c[i]);
        }
        final int cell = Long.numberOfTrailingZeros(line);
        mLines[cell][sizes[cell]++] = line;
      }
    }
  }

  private int transform(final char[] image, final int layer) {
    return image[layer & 255] | image[256 + (layer >>> 8)];
  }

  // Permute the other layers and apply simultaneous row and column
  // permutations preserving the occupied cells of the first layer.
  private long canonical(final long used, final int cell) {
    final int a = (int) (used >>> mArea) & mMask;
    final int b = (int) (used >>> (2 * mArea)) & mMask;
    final int c = (int) (used >>> (3 * mArea)) & mMask;
    long best = Long.MAX_VALUE;
    for (final char[] image : mSymmetry.get(cell)) {
      final int x = transform(image, a);
      final int y = transform(image, b);
      final int z = transform(image, c);
      final int lo = Math.min(x, Math.min(y, z));
      final int hi = Math.max(x, Math.max(y, z));
      final int mid = x + y + z - lo - hi;
      best = Math.min(best, ((long) lo << 32) | ((long) mid << 16) | hi);
    }
    return best;
  }

  private long count(final long used, final int cell) {
    if (cell == mArea) {
      return 1;
    }
    // The number of occupied cells in the other layers determines cell.
    final long key = canonical(used, cell);
    final Long cached = mCounts.get(key);
    if (cached != null) {
      return cached;
    }
    long sum = 0;
    for (final long line : mLines[cell]) {
      if ((used & line) == 0) {
        sum = Math.addExact(sum, count(used | line, cell + 1));
      }
    }
    mCounts.put(key, sum);
    return sum;
  }

  @Override
  public Z next() {
    if (++mN > 4) {
      throw new UnsupportedOperationException();
    }
    mArea = mN * mN;
    mMask = (1 << mArea) - 1;
    prepare();
    final long ways = count(0, 0);
    mCounts.clear();
    mSymmetry.clear();
    return Functions.FACTORIAL.z(mArea).multiply(ways);
  }
}
