package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.BinaryTripleGridProfiles.Counter;
import irvine.oeis.BinaryTripleGridProfiles.ProfileStrip;
import irvine.oeis.BinaryTripleGridProfiles.TailStrip;

/**
 * Counts binary arrays with specified forbidden horizontal and vertical triples.
 * @author Gregory Morse
 */
public class BinaryTripleGridSequence extends AbstractSequence {

  private static final int LIMB_BITS = 63;

  /** Enumeration of board dimensions. */
  public enum Layout {
    /** Square boards. */
    SQUARE,
    /** Positive rectangular dimensions read by antidiagonals. */
    ANTIDIAGONAL
  }

  private static final class Plan {
    private final int[] mGather;
    private final int[] mScatter;
    private final int[] mInput;
    private final int[] mLow;
    private final int[] mHigh;
    private final int mSize;

    private Plan(final int width, final int[] words, final int middle, final int forbidden) {
      final int[] low = new int[width];
      final int[] high = new int[width];
      int active = 0;
      int count = 0;
      int inputOn = 0;
      int inputOff = 0;
      int outputOn = 0;
      int outputOff = 0;
      boolean possible = true;
      for (int j = 0; j < width; ++j) {
        final int bit = 1 << j;
        final int b = (middle & bit) == 0 ? 0 : 2;
        final int lo = permitted(forbidden, b);
        final int hi = permitted(forbidden, b + 1);
        if (lo != 0 && hi != 0 && lo != hi) {
          active |= bit;
          low[count] = lo;
          high[count++] = hi;
        } else {
          // A trivial factor contributes restrictions, but no tensor dimension.
          final int in = lo | hi;
          if (in == 0) {
            possible = false;
          } else if (in == 1) {
            inputOff |= bit;
          } else if (in == 2) {
            inputOn |= bit;
          }
          if (lo == 0) {
            outputOn |= bit;
          }
          if (hi == 0) {
            outputOff |= bit;
          }
        }
      }
      mLow = Arrays.copyOf(low, count);
      mHigh = Arrays.copyOf(high, count);
      mSize = 1 << count;
      mGather = new int[words.length];
      mScatter = new int[words.length];
      final int[] input = new int[words.length];
      final Map<Integer, Integer> bins = new HashMap<>();
      for (int k = 0; k < words.length; ++k) {
        final int word = words[k];
        final int projected = project(word, active);
        if (possible && (word & inputOn) == inputOn && (word & inputOff) == 0) {
          final int bin = bins.computeIfAbsent(projected, x -> bins.size());
          mGather[k] = bin;
          input[bin] = projected;
        } else {
          mGather[k] = -1;
        }
        mScatter[k] = possible && (word & outputOn) == outputOn && (word & outputOff) == 0 ? projected : -1;
      }
      mInput = Arrays.copyOf(input, bins.size());
    }

    private static int permitted(final int forbidden, final int tail) {
      return ((forbidden & 1 << tail) == 0 ? 1 : 0) | ((forbidden & 1 << (tail + 4)) == 0 ? 2 : 0);
    }

    private static int project(final int word, final int mask) {
      int remaining = mask;
      int target = 1;
      int projected = 0;
      while (remaining != 0) {
        final int bit = remaining & -remaining;
        if ((word & bit) != 0) {
          projected |= target;
        }
        remaining ^= bit;
        target <<= 1;
      }
      return projected;
    }

    private static Z sum(final int mask, final Z a, final Z b) {
      switch (mask) {
        case 0:
          return Z.ZERO;
        case 1:
          return a;
        case 2:
          return b;
        default:
          return a.add(b);
      }
    }

    private void transform(final long[] older, final int oldLimbs, final long[] counts, final int limbs) {
      Arrays.fill(counts, 0, mSize * limbs, 0);
      for (int k = 0; k < mInput.length; ++k) {
        System.arraycopy(older, k * oldLimbs, counts, mInput[k] * limbs, oldLimbs);
      }
      for (int j = 0, stride = limbs; j < mLow.length; ++j, stride <<= 1) {
        final int low = mLow[j];
        final int high = mHigh[j];
        if (low == 1 && high == 2) {
          continue;
        }
        for (int start = 0; start < mSize * limbs; start += 2 * stride) {
          for (int i = start; i < start + stride; i += limbs) {
            long carry = 0;
            for (int b = i, end = i + limbs; b < end; ++b) {
              final long a = counts[b];
              final long c = counts[b + stride];
              final long sum = a + c + carry;
              counts[b] = low == 1 ? a : low == 2 ? c : sum & Long.MAX_VALUE;
              counts[b + stride] = high == 1 ? a : high == 2 ? c : sum & Long.MAX_VALUE;
              carry = sum >>> LIMB_BITS;
            }
          }
        }
      }
    }

    private static void apply(final int[] low, final int[] upper, final Z[] counts) {
      // Apply each two-by-two column operator independently.
      for (int j = 0, bit = 1; j < low.length; ++j, bit <<= 1) {
        for (int start = 0; start < counts.length; start += 2 * bit) {
          for (int i = start; i < start + bit; ++i) {
            final int high = i + bit;
            final Z a = counts[i];
            final Z b = counts[high];
            counts[i] = sum(low[j], a, b);
            counts[high] = sum(upper[j], a, b);
          }
        }
      }
    }
  }

  private interface StripCounter {
    Z count(int height);
  }

  private static final class Strip implements StripCounter {
    private final int[] mWords;
    private final int mWidth;
    private final int mForbidden;
    private final List<Z> mTotals = new ArrayList<>();
    private Plan[] mPlans;
    private long[][] mWeights;
    private int mLimbs = 1;
    private int mWorkSize;

    private Strip(final int width, final int horizontal, final int order, final int vertical) {
      mWidth = width;
      mForbidden = vertical;
      mWords = legalWords(width, horizontal, order);
      final Z count = Z.valueOf(mWords.length);
      mTotals.add(Z.ONE);
      mTotals.add(count);
      mTotals.add(count.square());
    }

    private static int[] legalWords(final int width, final int forbidden, final int order) {
      if (width >= Integer.SIZE - 1) {
        throw new UnsupportedOperationException("Row masks exceed the width of an int");
      }
      final List<Integer> legal = new ArrayList<>();
      rows(0, 0, width, forbidden, order, legal);
      return legal.stream().mapToInt(Integer::intValue).toArray();
    }

    private static void rows(final int code, final int length, final int width, final int forbidden, final int order,
                             final List<Integer> legal) {
      if (length == width) {
        legal.add(code);
      } else {
        for (int digit = 0; digit < 2; ++digit) {
          final int next = (code << 1) | digit;
          if (length < order - 1 || (forbidden & 1 << (next & ((1 << order) - 1))) == 0) {
            rows(next, length + 1, width, forbidden, order, legal);
          }
        }
      }
    }

    private void initialize() {
      mPlans = new Plan[mWords.length];
      mWeights = new long[mWords.length][];
      for (int b = 0; b < mWords.length; ++b) {
        final Plan plan = new Plan(mWidth, mWords, mWords[b], mForbidden);
        mPlans[b] = plan;
        mWorkSize = Math.max(mWorkSize, plan.mSize);
        mWeights[b] = new long[plan.mInput.length];
        for (final int p : plan.mGather) {
          if (p >= 0) {
            ++mWeights[b][p];
          }
        }
      }
    }

    private static void add(final long[] to, final int dest, final long[] from, final int src, final int limbs) {
      long carry = 0;
      for (int k = 0; k < limbs; ++k) {
        final long sum = to[dest + k] + from[src + k] + carry;
        to[dest + k] = sum & Long.MAX_VALUE;
        carry = sum >>> LIMB_BITS;
      }
    }

    private Z step(final int limbs, final long[] counts) {
      final long[][] next = new long[mWords.length][];
      for (int b = 0; b < mWords.length; ++b) {
        next[b] = new long[mPlans[b].mInput.length * limbs];
      }
      final long[] total = new long[limbs];
      for (int b = 0; b < mWords.length; ++b) {
        final Plan plan = mPlans[b];
        plan.transform(mWeights[b], mLimbs, counts, limbs);
        for (int c = 0; c < mWords.length; ++c) {
          final int p = plan.mScatter[c];
          if (p >= 0) {
            final int src = p * limbs;
            add(total, 0, counts, src, limbs);
            // Keep only the older-row information needed by the next transfer.
            final int q = mPlans[c].mGather[b];
            if (q >= 0) {
              add(next[c], q * limbs, counts, src, limbs);
            }
          }
        }
      }
      mWeights = next;
      mLimbs = limbs;
      Z sum = Z.ZERO;
      for (int k = limbs - 1; k >= 0; --k) {
        sum = sum.shiftLeft(LIMB_BITS).add(total[k]);
      }
      return sum;
    }

    @Override
    public Z count(final int height) {
      if (height >= mTotals.size()) {
        if (mPlans == null) {
          initialize();
        }
        // Tensor intermediates count grids with some boundary bits fixed.
        // At most 2^(width * height) possibilities fit in these limbs.
        final int limbs = Math.toIntExact((long) mWidth * height / LIMB_BITS + 1);
        final long[] counts = new long[Math.multiplyExact(mWorkSize, limbs)];
        while (height >= mTotals.size()) {
          mTotals.add(step(limbs, counts));
        }
      }
      return mTotals.get(height);
    }
  }

  private static final class PairStrip implements StripCounter {
    private final int[] mWords;
    private final int[] mLow;
    private final int[] mHigh;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[] mWeights;

    private PairStrip(final int width, final int horizontal, final int order, final int pair) {
      mWords = Strip.legalWords(width, horizontal, order);
      mLow = new int[width];
      mHigh = new int[width];
      final int permitted = 3 ^ (1 << (pair >>> 1));
      Arrays.fill(mLow, (pair & 1) == 0 ? permitted : 3);
      Arrays.fill(mHigh, (pair & 1) == 0 ? 3 : permitted);
      mWeights = new Z[mWords.length];
      Arrays.fill(mWeights, Z.ONE);
      mTotals.add(Z.ONE);
      mTotals.add(Z.valueOf(mWords.length));
    }

    @Override
    public Z count(final int height) {
      while (height >= mTotals.size()) {
        final Z[] counts = new Z[1 << mLow.length];
        Arrays.fill(counts, Z.ZERO);
        for (int k = 0; k < mWords.length; ++k) {
          counts[mWords[k]] = mWeights[k];
        }
        Plan.apply(mLow, mHigh, counts);
        Z total = Z.ZERO;
        for (int k = 0; k < mWords.length; ++k) {
          mWeights[k] = counts[mWords[k]];
          total = total.add(mWeights[k]);
        }
        mTotals.add(total);
      }
      return mTotals.get(height);
    }
  }

  private static final class HeightStrip implements StripCounter {
    private final int[][] mLow;
    private final int[][] mHigh;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[][] mWeights;

    private HeightStrip(final int height, final int forbidden) {
      final int size = height + 1;
      mLow = new int[size][size];
      mHigh = new int[size][size];
      for (int b = 0; b < size; ++b) {
        for (int c = 0; c < size; ++c) {
          int low = 0;
          int high = height;
          for (int pattern = 0; pattern < 8; ++pattern) {
            if ((forbidden & 1 << pattern) != 0) {
              final int zeros = Math.max((pattern & 2) == 0 ? b : 0, (pattern & 1) == 0 ? c : 0);
              final int ones = Math.min((pattern & 2) == 0 ? height : b, (pattern & 1) == 0 ? height : c);
              if (zeros < ones) {
                if ((pattern & 4) == 0) {
                  low = Math.max(low, ones);
                } else {
                  high = Math.min(high, zeros);
                }
              }
            }
          }
          mLow[b][c] = low;
          mHigh[b][c] = high;
        }
      }
      mTotals.add(Z.ONE);
      mTotals.add(Z.valueOf(size));
      mTotals.add(Z.valueOf(size).square());
    }

    @Override
    public Z count(final int width) {
      final int size = mLow.length;
      if (width >= mTotals.size() && mWeights == null) {
        mWeights = new Z[size][size];
        for (final Z[] row : mWeights) {
          Arrays.fill(row, Z.ONE);
        }
      }
      final Z[] prefix = new Z[size + 1];
      prefix[0] = Z.ZERO;
      while (width >= mTotals.size()) {
        final Z[][] next = new Z[size][size];
        Z total = Z.ZERO;
        for (int b = 0; b < size; ++b) {
          for (int a = 0; a < size; ++a) {
            prefix[a + 1] = prefix[a].add(mWeights[b][a]);
          }
          for (int c = 0; c < size; ++c) {
            final int lo = mLow[b][c];
            final int hi = mHigh[b][c];
            final Z ways = lo > hi ? Z.ZERO : prefix[hi + 1].subtract(prefix[lo]);
            next[c][b] = ways;
            total = total.add(ways);
          }
        }
        mWeights = next;
        mTotals.add(total);
      }
      return mTotals.get(width);
    }
  }

  private final Layout mLayout;
  private final int mHorizontal;
  private final int mVertical;
  private final Map<Integer, StripCounter> mStrips = new HashMap<>();
  private final Map<Integer, HeightStrip> mHeights = new HashMap<>();
  private final Map<Integer, Counter> mProfiles = new HashMap<>();
  private final Map<Integer, Counter> mTails = new HashMap<>();
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param layout enumeration of board dimensions
   * @param horizontal forbidden horizontal triples as a bit set of their binary codes
   * @param vertical forbidden vertical triples as a bit set of their binary codes
   */
  public BinaryTripleGridSequence(final int offset, final Layout layout, final int horizontal, final int vertical) {
    super(offset);
    mN = offset - 1;
    mLayout = layout;
    mHorizontal = horizontal;
    mVertical = vertical;
  }

  private static int restrictedPair(final int forbidden) {
    if (Integer.bitCount(forbidden) == 2) {
      final int a = Integer.numberOfTrailingZeros(forbidden);
      final int b = Integer.numberOfTrailingZeros(forbidden & (forbidden - 1));
      if ((a ^ b) == 1) {
        return a >>> 1;
      }
      if ((a ^ b) == 2) {
        return (a >>> 1 & 2) | (a & 1);
      }
      if ((a ^ b) == 4) {
        return a & 3;
      }
    }
    return -1;
  }

  private static boolean monotone(final int pair) {
    return pair == 1 || pair == 2;
  }

  private static Z path(final int length, final int weight) {
    if (length == 0) {
      return Z.ONE;
    }
    Z low = Z.ONE;
    Z high = Z.valueOf(weight).add(1);
    for (int k = 2; k <= length; ++k) {
      final Z next = high.add(low.multiply(weight));
      low = high;
      high = next;
    }
    return high;
  }

  private static Z line(final int length, final int pair) {
    return monotone(pair) ? Z.valueOf((long) length + 1) : path(length, 1);
  }

  private static Z pairGrid(final int height, final int width, final int a, final int b) {
    if (height == 1) {
      return line(width, a);
    } else if (width == 1) {
      return line(height, b);
    } else if (monotone(a) && monotone(b)) {
      return Binomial.binomial((long) height + width, height);
    } else if (!monotone(a) && !monotone(b)) {
      // The opposite equal-pair exclusions force a checkerboard.
      return Z.TWO;
    } else if (monotone(a)) {
      return path(height, width);
    } else {
      return path(width, height);
    }
  }

  private static int[] parts(final int size, final int forbidden, final int pair) {
    if (pair < 0) {
      return new int[] {size};
    }
    final int a = Integer.numberOfTrailingZeros(forbidden);
    final int b = Integer.numberOfTrailingZeros(forbidden & (forbidden - 1));
    // Missing middle bits separate the parity classes. The other
    // two possibilities detach either the first or the last cell.
    return (a ^ b) == 2 ? new int[] {size / 2 + size % 2, size / 2} : new int[] {size - 1, 1};
  }

  private static StripCounter strip(final int width, final int h, final int order, final int v, final int vPair) {
    return vPair >= 0 ? new PairStrip(width, h, order, vPair) : new Strip(width, h, order, v);
  }

  private static double orientationCost(final int height, final int width, final int horizontal, final int vertical,
                                        final int hPair, final int vPair) {
    if (width >= Integer.SIZE - 1) {
      return Double.POSITIVE_INFINITY;
    }
    if (vPair >= 0) {
      return 4.0 * Math.max(1, height - 1) * width * (1L << width);
    }
    final int order = hPair < 0 ? 3 : 2;
    final int forbidden = hPair < 0 ? horizontal : 1 << hPair;
    final int mask = (1 << (order - 1)) - 1;
    final int[] weights = new int[2];
    for (int digit = 0; digit < 2; ++digit) {
      final int low = Plan.permitted(vertical, 2 * digit);
      final int high = Plan.permitted(vertical, 2 * digit + 1);
      weights[digit] = low != 0 && high != 0 && low != high ? 2 : 1;
    }
    final long[] ordinary = new long[mask + 1];
    final long[] weighted = new long[mask + 1];
    ordinary[0] = 1;
    weighted[0] = 1;
    for (int i = 0; i < width; ++i) {
      final long[] next = new long[mask + 1];
      final long[] nextWeighted = new long[mask + 1];
      for (int state = 0; state <= mask; ++state) {
        for (int digit = 0; digit < 2; ++digit) {
          final int word = 2 * state + digit;
          if (i < order - 1 || (forbidden & 1 << word) == 0) {
            next[word & mask] += ordinary[state];
            nextWeighted[word & mask] += weights[digit] * weighted[state];
          }
        }
      }
      System.arraycopy(next, 0, ordinary, 0, next.length);
      System.arraycopy(nextWeighted, 0, weighted, 0, nextWeighted.length);
    }
    // The pair tables scale with the number of legal words, not 4^width.
    // Each active bit doubles the corresponding middle row's tensor.
    final double words = Arrays.stream(ordinary).sum();
    return Math.max(1, height - 2) * (words * words + width * (double) Arrays.stream(weighted).sum());
  }

  private Z board(final int rows, final int cols, final int hPair, final int vPair) {
    final boolean transpose = orientationCost(cols, rows, mVertical, mHorizontal, vPair, hPair)
      < orientationCost(rows, cols, mHorizontal, mVertical, hPair, vPair);
    final int width = transpose ? rows : cols;
    final int height = transpose ? cols : rows;
    final int hp = transpose ? vPair : hPair;
    final int vp = transpose ? hPair : vPair;
    final int h = hp >= 0 ? 1 << hp : transpose ? mVertical : mHorizontal;
    final int v = transpose ? mHorizontal : mVertical;
    final int order = hp >= 0 ? 2 : 3;
    if (width > 10) {
      return strip(width, h, order, v, vp).count(height);
    }
    return mStrips.computeIfAbsent(transpose ? -width : width, k -> strip(width, h, order, v, vp)).count(height);
  }

  private static int exceptional(final int forbidden) {
    if (forbidden == (1 << 1 | 1 << 4)) {
      return 0;
    }
    if (forbidden == (1 << 3 | 1 << 6)) {
      return 1;
    }
    return -1;
  }

  private static Z blocks(final int height, final int width) {
    final Z single = line(width, 0);
    if (height == 0) {
      return Z.ONE;
    }
    Z previous = Z.ONE;
    Z current = single.add(1);
    Z prefix = Z.ZERO;
    for (int n = 2; n <= height; ++n) {
      // A regular row alone is arbitrary; longer regular blocks
      // between exceptional rows must be checkerboards.
      final Z next = current.add(2).add(single.multiply(previous)).add(prefix.multiply2());
      prefix = prefix.add(previous);
      previous = current;
      current = next;
    }
    return current;
  }

  private static Z withPair(final int rows, final int cols, final int pair, final int forbidden) {
    Z total = Z.ONE;
    for (final int r : parts(rows, forbidden, pair)) {
      if (r > 0) {
        if (cols == 1) {
          total = total.multiply(line(r, pair));
        } else if (monotone(pair)) {
          // Exceptional rows form an end block of a monotone column system.
          Z ways = Z.ZERO;
          for (int h = 0; h <= r; ++h) {
            ways = ways.add(path(cols, h));
          }
          total = total.multiply(ways);
        } else {
          total = total.multiply(blocks(r, cols));
        }
      }
    }
    return total;
  }

  private Z exceptionalCount(final int rows, final int cols, final int hPair, final int vPair) {
    final int h = exceptional(mHorizontal);
    final int v = exceptional(mVertical);
    if (h >= 0 && v >= 0 && h != v) {
      if (rows == 1 || cols == 1) {
        final int length = Math.max(rows, cols);
        return length == 1 ? Z.TWO : line(length, 0).add(1);
      }
      // Opposite exceptional rows and columns cannot coexist.
      return blocks(rows, cols).add(blocks(cols, rows)).subtract(2);
    }
    if (h >= 0 && vPair >= 0 && vPair != 3 * h) {
      return withPair(rows, cols, vPair, mVertical);
    }
    if (v >= 0 && hPair >= 0 && hPair != 3 * v) {
      return withPair(cols, rows, hPair, mHorizontal);
    }
    return null;
  }

  private Z monotoneColumns(final int rows, final int cols, final int h, final int v, final int pair) {
    Z total = Z.ONE;
    for (final int height : parts(rows, v, pair)) {
      if (height > 0) {
        total = total.multiply(mHeights.computeIfAbsent(height, a -> new HeightStrip(a, h)).count(cols));
      }
    }
    return total;
  }

  private static boolean alternates(final int forbidden) {
    return forbidden == (1 << 1 | 1 << 6) || forbidden == (1 << 3 | 1 << 4);
  }

  private Z profiles(final int rows, final int cols, final int forbidden, final int pair, final boolean transpose) {
    final Counter strip = mProfiles.computeIfAbsent(transpose ? -cols : cols, k -> new ProfileStrip(cols, forbidden, pair));
    Z total = Z.ONE;
    for (final int height : parts(rows, forbidden, pair)) {
      total = total.multiply(strip.count(height));
    }
    return total;
  }

  private static boolean sparseTail(final int pair, final int forbidden) {
    if (pair != 0 && pair != 3) {
      return false;
    }
    final int normal = pair == 3 ? Integer.reverse(forbidden) >>> 24 : forbidden;
    return normal == (1 << 3 | 1 << 5) || normal == (1 << 5 | 1 << 6);
  }

  private Z sparseColumns(final int rows, final int cols, final int forbidden, final int pair) {
    // Reversal and complementation normalize the two constraints.
    final Counter strip = mTails.computeIfAbsent(rows, TailStrip::new);
    Z total = Z.ONE;
    for (final int width : parts(cols, forbidden, pair)) {
      total = total.multiply(strip.count(width));
    }
    return total;
  }

  private Z count(final int rows, final int cols) {
    final int hPair = restrictedPair(mHorizontal);
    final int vPair = restrictedPair(mVertical);
    final Z exceptional = exceptionalCount(rows, cols, hPair, vPair);
    if (exceptional != null) {
      return exceptional;
    }
    // A monotone column is determined by its height. Each
    // forbidden triple bounds the first height in one direction.
    if (hPair < 0 && monotone(vPair)) {
      return monotoneColumns(rows, cols, mHorizontal, mVertical, vPair);
    }
    if (vPair < 0 && monotone(hPair)) {
      return monotoneColumns(cols, rows, mVertical, mHorizontal, hPair);
    }
    final boolean altH = alternates(mHorizontal);
    final boolean altV = alternates(mVertical);
    if (altH || altV) {
      // Reversing each row, if needed, normalizes its forbidden triples.
      return !altH || altV && rows < cols
        ? profiles(cols, rows, mHorizontal, hPair, true)
        : profiles(rows, cols, mVertical, vPair, false);
    }
    if (sparseTail(hPair, mVertical)) {
      return sparseColumns(rows, cols, mHorizontal, hPair);
    }
    if (sparseTail(vPair, mHorizontal)) {
      return sparseColumns(cols, rows, mVertical, vPair);
    }
    final boolean closed = hPair >= 0 && vPair >= 0 && (hPair != vPair || monotone(hPair));
    Z total = Z.ONE;
    for (final int r : parts(rows, mVertical, vPair)) {
      for (final int c : parts(cols, mHorizontal, hPair)) {
        if (r > 0 && c > 0) {
          total = total.multiply(closed ? pairGrid(r, c, hPair, vPair) : board(r, c, hPair, vPair));
        }
      }
    }
    return total;
  }

  @Override
  public Z next() {
    ++mN;
    if (mLayout == Layout.SQUARE) {
      return count(mN, mN);
    }
    int row = mN;
    int diagonal = 1;
    while (row > diagonal) {
      row -= diagonal;
      ++diagonal;
    }
    return count(row, diagonal + 1 - row);
  }
}
