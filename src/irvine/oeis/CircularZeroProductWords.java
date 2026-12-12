package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts circular words with zero sum and zero sum of neighboring products.
 * @author Gregory Morse
 */
public class CircularZeroProductWords extends UpperLeftTriangle {

  private final Map<Integer, Z[]> mColumns = new HashMap<>();

  /** Construct the rectangle counts, read by antidiagonals. */
  public CircularZeroProductWords() {
    super(1, 1, 1, -1);
    hasRAM(true);
  }

  private static final class Layer {
    private final int mMinSum;
    private final int mMaxSum;
    private final int mProductBound;
    private final int mProductSpan;
    private final int mWords;
    private final long[][] mCounts;

    Layer(final int bound, final int first, final int length, final int limit, final int words) {
      final int left = (limit - length) * bound;
      final int seen = (length - 1) * bound;
      mMinSum = Math.max(first - seen, -left);
      mMaxSum = Math.min(first + seen, left);
      mProductBound = Math.min(seen * bound, (left + first) * bound);
      mProductSpan = 2 * mProductBound + 1;
      mWords = words;
      final int cells = Math.multiplyExact(mProductSpan, mMaxSum - mMinSum + 1);
      mCounts = new long[2 * bound + 1][Math.multiplyExact(cells, words)];
    }

    private int index(final int sum, final int product) {
      return ((sum - mMinSum) * mProductSpan + product + mProductBound) * mWords;
    }

    private Z count(final int last, final int sum, final int product) {
      if (sum < mMinSum || sum > mMaxSum || Math.abs(product) > mProductBound) {
        return Z.ZERO;
      }
      final int start = index(sum, product);
      Z total = Z.ZERO;
      for (int k = mWords - 1; k >= 0; --k) {
        final long word = mCounts[last][start + k];
        total = total.shiftLeft(Long.SIZE).add(Z.valueOf(word & Long.MAX_VALUE));
        if (word < 0) {
          total = total.add(Z.ONE.shiftLeft(Long.SIZE - 1));
        }
      }
      return total;
    }

    private void add(final long[] from, final int src, final long[] to, final int dst) {
      long carry = 0;
      for (int k = 0; k < mWords; ++k) {
        final long a = from[src + k];
        if (a != 0 || carry != 0) {
          final long b = to[dst + k];
          final long c = a + b;
          final long d = c + carry;
          carry = Long.compareUnsigned(c, b) < 0 || Long.compareUnsigned(d, c) < 0 ? 1 : 0;
          to[dst + k] = d;
        }
      }
      int k = dst + mWords;
      while (carry != 0) {
        carry = ++to[k++] == 0 ? 1 : 0;
      }
    }

    private void transfer(final int bound, final Layer next) {
      final int alphabet = mCounts.length;
      for (int u = 0; u < alphabet; ++u) {
        final long[] from = mCounts[u];
        for (int v = 0; v < alphabet; ++v) {
          final long[] to = next.mCounts[v];
          final int ds = v - bound;
          final int dp = (u - bound) * ds;
          final int loS = Math.max(mMinSum, next.mMinSum - ds);
          final int hiS = Math.min(mMaxSum, next.mMaxSum - ds);
          final int loP = Math.max(-mProductBound, -next.mProductBound - dp);
          final int hiP = Math.min(mProductBound, next.mProductBound - dp);
          final int count = hiP - loP + 1;
          if (count > 0) {
            for (int s = loS; s <= hiS; ++s) {
              int src = index(s, loP);
              int dst = next.index(s + ds, loP + dp);
              if (next.mWords == 1) {
                for (int j = 0; j < count; ++j) {
                  to[dst++] += from[src++];
                }
              } else {
                for (int j = 0; j < count; ++j) {
                  add(from, src, to, dst);
                  src += mWords;
                  dst += next.mWords;
                }
              }
            }
          }
        }
      }
    }
  }

  private Z[] computeColumn(final int bound, final int limit) {
    final Z[] counts = new Z[limit + 1];
    for (int n = 0; n <= limit; ++n) {
      counts[n] = Z.ZERO;
    }
    final long alphabet = 2L * bound + 1;
    final int[] widths = new int[limit + 1];
    Z maximum = Z.ONE;
    for (int n = 1; n <= limit; ++n) {
      widths[n] = (maximum.bitLength() + Long.SIZE - 1) / Long.SIZE;
      maximum = maximum.multiply(alphabet);
    }
    // Negating the word preserves the product sum and the zero-sum condition.
    for (int first = 0; first <= bound; ++first) {
      Layer layer = new Layer(bound, first, 1, limit, widths[1]);
      layer.mCounts[first + bound][layer.index(first, 0)] = 1;
      for (int n = 2; n <= limit; ++n) {
        final Layer next = new Layer(bound, first, n, limit, widths[n]);
        layer.transfer(bound, next);
        layer = next;
        if (n >= 3) {
          Z count = Z.ZERO;
          for (int last = -bound; last <= bound; ++last) {
            count = count.add(layer.count(last + bound, 0, -first * last));
          }
          counts[n] = counts[n].add(first == 0 ? count : count.multiply2());
        }
      }
    }
    return counts;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int length = n + 2;
    if (k == 0 || length == 3) {
      return Z.ONE;
    }
    if (length == 4) {
      return Z.valueOf(2L * k + 1).square();
    }
    if (k > 7 && length <= 9) {
      final Sequence shortWords = new ShortCircularZeroProductWords(length);
      shortWords.skip(k - 1);
      return shortWords.next();
    }
    Z[] column = mColumns.get(k);
    if (column == null || column.length <= length) {
      final int limit = k > 7 ? length : length + Math.max(4, length / 4);
      column = computeColumn(k, limit);
      mColumns.put(k, column);
    }
    return column[length];
  }
}
