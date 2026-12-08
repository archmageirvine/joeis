package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts rectangles with specified sums in their 2 by 2 blocks.
 * @author Gregory Morse
 */
public class BlockSumArray extends UpperLeftTriangle {

  private static final long LIMB_MASK = 0xffffffffL;
  private static final int CACHED_WORDS = 1 << 22;
  private final int mQ;
  private final int mDivisor;
  private final int[][] mPrevious;
  private final int[][] mIntervals;
  private final boolean[] mPrefix;
  private final int mHeads;
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private final Map<Integer, Strip> mStrips = new LinkedHashMap<>(16, 0.75f, true);
  private Strip mLargeStrip;
  private int mCached = 0;

  /**
   * Define the rectangle array.
   * @param offset sequence offset
   * @param rows first row dimension
   * @param cols first column dimension
   * @param alphabet number of nonnegative values
   * @param divisor normalization factor attached to the count
   * @param sums allowed sums of the four corners
   */
  public BlockSumArray(final int offset, final int rows, final int cols, final int alphabet,
                       final int divisor, final int... sums) {
    super(offset, rows, cols, -1);
    if (alphabet < 1 || alphabet > 31 || divisor <= 0) {
      throw new IllegalArgumentException();
    }
    mQ = alphabet;
    mDivisor = divisor;
    final boolean[] allowed = new boolean[4 * (alphabet - 1) + 1];
    for (final int sum : sums) {
      allowed[sum] = true;
    }
    boolean complement = true;
    for (int s = 0; s < allowed.length; ++s) {
      complement &= allowed[s] == allowed[allowed.length - 1 - s];
    }
    mHeads = complement ? (mQ + 1) / 2 : mQ;
    mPrevious = new int[3 * mQ - 2][];
    mIntervals = new int[mPrevious.length][];
    for (int sum = 0; sum < mPrevious.length; ++sum) {
      final int[] digits = new int[mQ];
      int used = 0;
      for (int a = 0; a < mQ; ++a) {
        if (allowed[sum + a]) {
          digits[used++] = a;
        }
      }
      mPrevious[sum] = Arrays.copyOf(digits, used);
      final int[] intervals = new int[2 * used];
      int n = 0;
      for (int k = 0; k < used; ++k) {
        final int a = digits[k];
        if (k == 0 || digits[k - 1] + 1 != a) {
          intervals[n++] = a;
        }
        if (k + 1 == used || digits[k + 1] != a + 1) {
          intervals[n++] = a + 1;
        }
      }
      mIntervals[sum] = Arrays.copyOf(intervals, n);
    }
    mPrefix = new boolean[mQ];
    for (int b = 0; b < mQ; ++b) {
      int direct = 0;
      int intervals = mQ * mQ;
      for (int x = 0; x < mQ; ++x) {
        for (int y = 0; y < mQ; ++y) {
          direct += mPrevious[b + x + y].length;
          intervals += mIntervals[b + x + y].length;
        }
      }
      mPrefix[b] = intervals < direct;
    }
    hasRAM(true);
  }

  private static final class Weights {
    private final int[] mValues;
    private final int mBits;
    private final Z mTotal;

    private Weights(final int[] values, final int bits, final Z total) {
      mValues = values;
      mBits = bits;
      mTotal = total;
    }
  }

  private final class Strip {
    private final int mWidth;
    private final int mRows;
    private final int mStoredRows;
    private int mHeight = 1;
    private int mBits = 1;
    private int mWords = 1;
    private int[] mValue;

    private Strip(final int width) {
      mWidth = width;
      mRows = Z.valueOf(mQ).pow(width).intValueExact();
      mStoredRows = mRows / mQ * mHeads;
      mValue = new int[mStoredRows];
      Arrays.fill(mValue, 1);
    }

    private Z extendRow() {
      // The next row receives at most mRows terms of the previous bit size.
      final int bits = mBits + Integer.SIZE - Integer.numberOfLeadingZeros(mRows - 1);
      final int words = (bits + 31) >>> 5;
      final int rowWords = Math.multiplyExact(mStoredRows, words);
      final int[] frontier = new int[Math.multiplyExact(rowWords, mQ)];
      final int stride = mQ * words;
      final int copyWords = Math.min(mWords, words);
      final int[] tile = new int[stride];
      for (int row = 0; row < mRows; row += mQ) {
        final int base = row / mQ * mHeads;
        for (int a = 0; a < mQ; ++a) {
          // Only the representative half of the first-digit alphabet is
          // stored when complementing all entries preserves the rule.
          final int code = a < mHeads ? row + a : mRows - 1 - row - a;
          final int source = code / mQ * mHeads + code % mQ;
          System.arraycopy(mValue, source * mWords, tile, a * words, copyWords);
        }
        for (int b = 0; b < mHeads; ++b) {
          System.arraycopy(tile, 0, frontier, (base + b) * stride, stride);
        }
      }
      mValue = null;
      contract(frontier, mWidth, words, mHeads);
      final Weights rows = collapse(frontier, mStoredRows, words, mHeads);
      mValue = rows.mValues;
      mBits = rows.mBits;
      mWords = words;
      return rows.mTotal;
    }

    private void extend(final int height, final List<Z> counts) {
      while (mHeight < height) {
        final Z next = extendRow();
        if (++mHeight - 2 == counts.size()) {
          counts.add(next);
        }
      }
    }
  }

  private void contract(final int[] frontier, final int width, final int words, final int heads) {
    // A state holds the lower prefix, upper suffix, and the last replaced
    // upper digit. Each fixed prefix and suffix gives one disjoint local tile
    // of q^2 states. Copy only that tile before updating the frontier in place.
    final int stride = mQ * words;
    final int[] tile = new int[mQ * stride];
    final long[] prefix = new long[(mQ + 1) * words];
    int previous = 1;
    for (int col = 1; col < width; ++col) {
      final int place = col == 1 ? heads : previous * mQ;
      final int step = place * stride;
      for (int outer = 0; outer < frontier.length; outer += mQ * step) {
        for (int lower = 0; lower < place; ++lower) {
          final int base = outer + lower * stride;
          final int b = lower / previous;
          for (int x = 0; x < mQ; ++x) {
            System.arraycopy(frontier, base + x * step, tile, x * stride, stride);
          }
          for (int x = 0; x < mQ; ++x) {
            final int start = x * stride;
            if (mPrefix[b]) {
              for (int a = 0; a < mQ; ++a) {
                for (int w = 0; w < words; ++w) {
                  final int index = a * words + w;
                  prefix[index + words] = prefix[index] + (tile[start + index] & LIMB_MASK);
                }
              }
            }
            for (int y = 0; y < mQ; ++y) {
              final int dest = base + y * step + x * words;
              long carry = 0;
              if (mPrefix[b]) {
                final int[] intervals = mIntervals[b + x + y];
                for (int w = 0; w < words; ++w) {
                  for (int a = 0; a < intervals.length; a += 2) {
                    carry += prefix[intervals[a + 1] * words + w] - prefix[intervals[a] * words + w];
                  }
                  frontier[dest + w] = (int) carry;
                  carry >>>= 32;
                }
              } else {
                final int[] allowed = mPrevious[b + x + y];
                for (int w = 0; w < words; ++w) {
                  for (final int a : allowed) {
                    carry += tile[start + a * words + w] & LIMB_MASK;
                  }
                  frontier[dest + w] = (int) carry;
                  carry >>>= 32;
                }
              }
            }
          }
        }
      }
      previous = place;
    }
  }

  private Weights collapse(final int[] frontier, final int size, final int words, final int heads) {
    final int stride = mQ * words;
    final int[] values = new int[size * words];
    final long[] totals = new long[words];
    int bits = 1;
    for (int row = 0; row < size; ++row) {
      final int multiplicity = heads < mQ && 2 * (row % heads) < mQ - 1 ? 2 : 1;
      long carry = 0;
      for (int w = 0; w < words; ++w) {
        for (int a = 0; a < mQ; ++a) {
          carry += frontier[row * stride + a * words + w] & LIMB_MASK;
        }
        final int value = (int) carry;
        values[row * words + w] = value;
        totals[w] += multiplicity * (value & LIMB_MASK);
        if (value != 0) {
          bits = Math.max(bits, 32 * (w + 1) - Integer.numberOfLeadingZeros(value));
        }
        carry >>>= 32;
      }
    }
    // At most Integer.MAX_VALUE unsigned words contribute to each limb.
    // Including the carried word still fits in a signed long.
    for (int w = 1; w < words; ++w) {
      totals[w] += totals[w - 1] >>> 32;
    }
    Z total = Z.valueOf(totals[words - 1]);
    for (int w = words - 2; w >= 0; --w) {
      total = total.shiftLeft(32).add(totals[w] & LIMB_MASK);
    }
    return new Weights(values, bits, total);
  }

  /**
   * Count transpose-symmetric squares.
   * @param side side length
   * @return the symmetric count divided by this array's normalization
   */
  public Z symmetric(final int side) {
    if (side < 2) {
      return normalize(Z.valueOf(mQ).pow(side));
    }
    int size = Z.valueOf(mQ).pow(side).intValueExact();
    int oldWords = 1;
    Weights current = null;
    for (int width = side - 1; width > 0; --width) {
      final int bits = (current == null ? 1 : current.mBits)
        + Integer.SIZE - Integer.numberOfLeadingZeros(size - 1);
      final int words = (bits + 31) >>> 5;
      final int[] frontier = new int[Math.multiplyExact(size, words)];
      // The first block in this row lies on the main diagonal, so the two
      // off-diagonal entries are the same old digit x. Eliminate the old
      // diagonal entry, then apply the ordinary contraction to the rest.
      final int square = mQ * mQ;
      for (int outer = 0; outer < size; outer += square) {
        for (int x = 0; x < mQ; ++x) {
          for (int y = 0; y < mQ; ++y) {
            final int dest = (outer + y * mQ + x) * words;
            final int[] allowed = mPrevious[2 * x + y];
            if (current == null) {
              frontier[dest] = allowed.length;
            } else {
              final int source = (outer + x * mQ) * oldWords;
              long carry = 0;
              for (int w = 0; w < words; ++w) {
                if (w < oldWords) {
                  for (final int a : allowed) {
                    carry += current.mValues[source + a * oldWords + w] & LIMB_MASK;
                  }
                }
                frontier[dest + w] = (int) carry;
                carry >>>= 32;
              }
            }
          }
        }
      }
      size /= mQ;
      contract(frontier, width, words, mQ);
      current = collapse(frontier, size, words, mQ);
      oldWords = words;
    }
    return normalize(current.mTotal);
  }

  /**
   * Count transpose-symmetric squares of side n+1.
   * @param n sequence index
   * @return the symmetric count divided by this array's normalization
   */
  public Z symmetricSquare(final long n) {
    return symmetric(Math.toIntExact(n + 1));
  }

  private void retain(final int width, final Strip strip) {
    final int weight = strip.mValue.length;
    if (weight > CACHED_WORDS) {
      // Do not rebuild a large fixed-width strip from height one on every
      // call. Keep at most one such strip, until another width is requested.
      mLargeStrip = strip;
    } else {
      while (weight + mCached > CACHED_WORDS || mStrips.size() >= 24) {
        final int old = mStrips.keySet().iterator().next();
        mCached -= mStrips.remove(old).mValue.length;
      }
      mStrips.put(width, strip);
      mCached += weight;
    }
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    if (width < 2) {
      return Z.valueOf(mQ).pow((long) rows * cols).divide(mDivisor);
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (counts.size() <= height - 2) {
      Strip strip = mStrips.remove(width);
      final Strip large = mLargeStrip;
      mLargeStrip = null;
      if (strip == null) {
        strip = large != null && large.mWidth == width ? large : new Strip(width);
      } else {
        mCached -= strip.mValue.length;
      }
      strip.extend(height, counts);
      retain(width, strip);
    }
    return normalize(counts.get(height - 2));
  }

  private Z normalize(final Z value) {
    if (mDivisor == 1) {
      return value;
    }
    final Z[] division = value.divideAndRemainder(Z.valueOf(mDivisor));
    if (!division[1].isZero()) {
      throw new ArithmeticException("Nonintegral normalized block count");
    }
    return division[0];
  }
}
