package irvine.math.group;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.IntFunction;

import irvine.math.z.Z;

/**
 * Zero-sum necklaces with local restrictions on triples of consecutive beads.
 * @author Gregory Morse
 */
public final class TripleNecklaces {

  /** Local rule for triples. */
  public enum Rule {
    /** First and second differences have absolute value at most k. */
    SECOND,
    /** No constant triple. */
    NO_CONSTANT,
    /** No consecutive rising triple with both increments one. */
    NO_RISE,
    /** No consecutive rising or falling triple with both increments of magnitude one. */
    NO_RUN;

    boolean allows(final int a, final int b, final int c, final int k) {
      switch (this) {
        case SECOND:
          return Math.abs(a - b) <= k && Math.abs(b - c) <= k && Math.abs(a - 2 * b + c) <= k;
        case NO_CONSTANT:
          return a != b || b != c;
        case NO_RISE:
          return b - a != 1 || c - b != 1;
        default:
          return b - a != c - b || Math.abs(c - b) != 1;
      }
    }

    int excluded(final int middle, final int last) {
      switch (this) {
        case NO_CONSTANT:
          return last == middle ? middle : -1;
        case NO_RISE:
          return last == middle + 1 ? middle - 1 : -1;
        default:
          return Math.abs(last - middle) == 1 ? 2 * middle - last : -1;
      }
    }
  }

  private static final class Layer {
    private final Z[][] mRows;
    private final int mLow;
    private final int mHigh;

    private Layer(final int width, final int low, final int high) {
      mRows = new Z[width * width][];
      mLow = low;
      mHigh = high;
    }

    private Z get(final int pair, final int sum) {
      final Z[] row = mRows[pair];
      if (row == null || sum < mLow || sum > mHigh || row[sum - mLow] == null) {
        return Z.ZERO;
      }
      return row[sum - mLow];
    }

    private void put(final int pair, final int sum, final Z count) {
      if (sum >= mLow && sum <= mHigh && !count.isZero()) {
        if (mRows[pair] == null) {
          mRows[pair] = new Z[mHigh - mLow + 1];
        }
        mRows[pair][sum - mLow] = count;
      }
    }
  }

  private final int mK;
  private final int mWidth;
  private final Rule mRule;
  private final boolean mReversal;
  private final Map<Integer, Z> mCache = new HashMap<>();
  private Layer[] mAnchors;
  private int mDepth = 2;

  /**
   * Prepare counts for a fixed alphabet and rule.
   * @param k greatest absolute label
   * @param rule local rule for triples
   * @param reversal whether reflections are included
   */
  public TripleNecklaces(final int k, final Rule rule, final boolean reversal) {
    if (reversal && rule == Rule.NO_RISE) {
      throw new IllegalArgumentException("The rule must be invariant under reversal");
    }
    mK = k;
    mWidth = 2 * k + 1;
    mRule = rule;
    mReversal = reversal;
    if (k <= 4) {
      mAnchors = new Layer[mWidth * mWidth];
    }
  }

  private int pair(final int a, final int b) {
    return a * mWidth + b;
  }

  private boolean start(final int a, final int b) {
    return (mRule == Rule.NO_RISE || a >= mK) && (mRule != Rule.SECOND || Math.abs(a - b) <= mK);
  }

  private int multiplier(final int a) {
    return mRule == Rule.NO_RISE || a == mK ? 1 : 2;
  }

  private Layer initial(final int a, final int b) {
    final Layer from = new Layer(mWidth, a + b, a + b);
    from.put(pair(a, b), a + b, Z.ONE);
    return from;
  }

  private Z get(final Layer layer, final int a, final int b, final int s) {
    return a >= 0 && a < mWidth ? layer.get(pair(a, b), s) : Z.ZERO;
  }

  private void stepBanded(final Layer from, final Layer to, final int b, final int s, final int weight) {
    final int first = Math.max(0, b - mK);
    final int last = Math.min(mWidth - 1, b + mK);
    int lo = 2 * b - first - mK;
    int hi = lo + 2 * mK;
    Z total = Z.ZERO;
    for (int a = Math.max(0, lo); a <= Math.min(mWidth - 1, hi); ++a) {
      total = total.add(from.get(pair(a, b), s));
    }
    for (int c = first; c <= last; ++c) {
      to.put(pair(b, c), s + weight * c, total);
      total = total.add(get(from, --lo, b, s)).subtract(get(from, hi--, b, s));
    }
  }

  private void stepSparse(final Layer from, final Layer to, final int b, final int s, final int weight) {
    Z total = Z.ZERO;
    for (int a = 0; a < mWidth; ++a) {
      total = total.add(from.get(pair(a, b), s));
    }
    if (!total.isZero()) {
      for (int c = 0; c < mWidth; ++c) {
        to.put(pair(b, c), s + weight * c, total.subtract(get(from, mRule.excluded(b, c), b, s)));
      }
    }
  }

  private Layer step(final Layer source, final int weight, final int min, final int max) {
    final Layer dest = new Layer(mWidth, Math.max(source.mLow, min), Math.min(source.mHigh + 2 * mK * weight, max));
    for (int b = 0; b < mWidth; ++b) {
      for (int s = source.mLow; s <= source.mHigh; ++s) {
        if (mRule == Rule.SECOND) {
          stepBanded(source, dest, b, s, weight);
        } else {
          stepSparse(source, dest, b, s, weight);
        }
      }
    }
    return dest;
  }

  private Z join(final int n, final int a, final int b, final Layer layer) {
    Z result = Z.ZERO;
    for (int c = 0; c < mWidth; ++c) {
      if (mRule.allows(c, a, b, mK)) {
        for (int d = 0; d < mWidth; ++d) {
          if (mRule.allows(d, c, a, mK)) {
            result = result.add(layer.get(pair(d, c), n * mK));
          }
        }
      }
    }
    return result.multiply(multiplier(a));
  }

  private Z uncached(final int n) {
    Z result = Z.ZERO;
    final int target = n * mK;
    for (int a = 0; a < mWidth; ++a) {
      for (int b = 0; b < mWidth; ++b) {
        if (start(a, b)) {
          Layer layer = initial(a, b);
          for (int j = 3; j <= n; ++j) {
            layer = step(layer, 1, target - 2 * mK * (n - j), target);
          }
          result = result.add(join(n, a, b, layer));
        }
      }
    }
    return result;
  }

  private Z cycle(final int n) {
    if (n == 1) {
      return mRule == Rule.NO_CONSTANT ? Z.ZERO : Z.ONE;
    }
    if (n == 2) {
      long result = 0;
      for (int a = -mK; a <= mK; ++a) {
        if (mRule.allows(a, -a, a, mK) && mRule.allows(-a, a, -a, mK)) {
          ++result;
        }
      }
      return Z.valueOf(result);
    }
    if (mCache.containsKey(n)) {
      return mCache.get(n);
    }
    if ((long) mWidth * mWidth * mWidth * mWidth * (2L * n * mK + 1) > 3500000) {
      mAnchors = null;
    }
    if (mAnchors == null) {
      final Z value = uncached(n);
      mCache.put(n, value);
      return value;
    }
    while (mDepth < n) {
      ++mDepth;
      Z total = Z.ZERO;
      for (int a = 0; a < mWidth; ++a) {
        for (int b = 0; b < mWidth; ++b) {
          if (start(a, b)) {
            final int p = pair(a, b);
            final Layer state = step(mDepth == 3 ? initial(a, b) : mAnchors[p], 1, 0, 2 * mK * mDepth);
            mAnchors[p] = state;
            total = total.add(join(mDepth, a, b, state));
          }
        }
      }
      mCache.put(mDepth, total);
    }
    return mCache.get(n);
  }

  private Z reflected(final int n, final boolean edge) {
    final boolean odd = (n & 1) != 0;
    final int length = n / 2 + (edge ? 0 : 1);
    final int w0 = edge ? 2 : 1;
    final int w1 = length == 2 && !odd && !edge ? 1 : 2;
    if (length == 1) {
      return mRule.allows(0, 0, 0, mK) ? Z.ONE : Z.ZERO;
    }
    final boolean lastEdge = odd || edge;
    Layer layer = new Layer(mWidth, 0, 2 * mK * (w0 + w1));
    for (int a = 0; a < mWidth; ++a) {
      for (int b = 0; b < mWidth; ++b) {
        if (mRule.allows(edge ? a : b, a, b, mK)) {
          layer.put(pair(a, b), w0 * a + w1 * b, Z.ONE);
        }
      }
    }
    final int target = n * mK;
    for (int j = 2; j < length; ++j) {
      layer = step(layer, j == length - 1 && !lastEdge ? 1 : 2, 0, target);
    }
    Z result = Z.ZERO;
    for (int a = 0; a < mWidth; ++a) {
      for (int b = 0; b < mWidth; ++b) {
        if (mRule.allows(a, b, lastEdge ? b : a, mK)) {
          result = result.add(layer.get(pair(a, b), target));
        }
      }
    }
    return result;
  }

  /**
   * Count orbits of length n with zero sum and the chosen local rule.
   * @param n number of beads
   * @return orbit count
   */
  public Z count(final long n) {
    final int length = Math.toIntExact(n);
    if (mRule == Rule.NO_CONSTANT && length < 3) {
      // Fewer than three beads cannot contain a constant triple.
      return length == 1 ? Z.ONE : Z.valueOf(mK + 1);
    }
    final IntFunction<Z> cycles = this::cycle;
    if (!mReversal) {
      return NecklaceOrbits.necklaces(length, cycles);
    }
    final Z edge = (length & 1) == 0 ? reflected(length, true) : Z.ZERO;
    return NecklaceOrbits.bracelets(length, cycles, reflected(length, false), edge);
  }

  /**
   * Supply an array indexed by length and radius.
   * @param rule local rule for triples
   * @param reversal whether reflections are included
   * @return array term function
   */
  public static BiFunction<Integer, Integer, Z> array(final Rule rule, final boolean reversal) {
    final Map<Integer, TripleNecklaces> byRadius = new HashMap<>();
    return (n, k) -> byRadius.computeIfAbsent(k, r -> new TripleNecklaces(r, rule, reversal)).count(n);
  }
}
