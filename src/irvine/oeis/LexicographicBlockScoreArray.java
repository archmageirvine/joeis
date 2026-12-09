package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays with lexicographically ordered rows and columns of 2 by 2 block scores.
 * @author Gregory Morse
 */
public class LexicographicBlockScoreArray extends UpperLeftTriangle {

  /** Scores of a 2 by 2 block in row-major order. */
  public enum Score {
    /** Determinant. */
    DETERMINANT,
    /** Permanent. */
    PERMANENT,
    /** Sum of the entries. */
    SUM,
    /** Sum of the squared entries. */
    SUM_OF_SQUARES,
    /** Maximum minus minimum. */
    RANGE,
    /** Sum of the maximum and minimum. */
    SUM_EXTREMES,
    /** Sum of the two medians. */
    SUM_MEDIANS,
    /** Difference of the sums of extremes and medians. */
    EXTREMES_MINUS_MEDIANS,
    /** Upper median minus lower median. */
    UPPER_MINUS_LOWER,
    /** Upper median minus minimum. */
    UPPER_MINUS_MINIMUM;

    private int value(final int a, final int b, final int c, final int d) {
      switch (this) {
        case DETERMINANT:
          return a * d - b * c;
        case PERMANENT:
          return a * d + b * c;
        case SUM:
          return a + b + c + d;
        case SUM_OF_SQUARES:
          return a * a + b * b + c * c + d * d;
        default:
          final int[] v = {a, b, c, d};
          Arrays.sort(v);
          switch (this) {
            case RANGE:
              return v[3] - v[0];
            case SUM_EXTREMES:
              return v[3] + v[0];
            case SUM_MEDIANS:
              return v[1] + v[2];
            case EXTREMES_MINUS_MEDIANS:
              return v[0] + v[3] - v[1] - v[2];
            case UPPER_MINUS_LOWER:
              return v[2] - v[1];
            default:
              return v[2] - v[0];
          }
      }
    }
  }

  private final int mAlphabet;
  private final char[] mTiles;
  private final boolean mRowsAscending;
  private final boolean mColumnsAscending;
  private final Map<Integer, Strip> mForward = new HashMap<>();
  private final Map<Integer, Strip> mTransposed = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   * @param score score of a 2 by 2 block
   * @param rowsAscending compare score rows in nondecreasing order
   * @param columnsAscending compare score columns in nondecreasing order
   */
  public LexicographicBlockScoreArray(final int offset, final int row, final int col, final int alphabet,
                                     final Score score, final boolean rowsAscending, final boolean columnsAscending) {
    super(offset, row, col, -1);
    mAlphabet = alphabet;
    mRowsAscending = rowsAscending;
    mColumnsAscending = columnsAscending;
    final int[][] pairs = new int[Math.multiplyExact(alphabet, alphabet)][2];
    for (int i = 0; i < pairs.length; ++i) {
      pairs[i][0] = i / alphabet;
      pairs[i][1] = i % alphabet;
    }
    final int[] values = new int[Math.multiplyExact(pairs.length, pairs.length)];
    int low = Integer.MAX_VALUE;
    int high = Integer.MIN_VALUE;
    for (int a = 0; a < pairs.length; ++a) {
      for (int b = 0; b < pairs.length; ++b) {
        final int value = score.value(pairs[a][0], pairs[a][1], pairs[b][0], pairs[b][1]);
        values[a * pairs.length + b] = value;
        low = Math.min(low, value);
        high = Math.max(high, value);
      }
    }
    if ((long) high - low > Character.MAX_VALUE) {
      throw new IllegalArgumentException("Block scores do not fit in a character");
    }
    mTiles = new char[values.length];
    for (int i = 0; i < values.length; ++i) {
      mTiles[i] = (char) (values[i] - low);
    }
    hasRAM(true);
  }

  private char tile(final char a, final char b, final char c, final char d) {
    return mTiles[((a * mAlphabet + b) * mAlphabet + c) * mAlphabet + d];
  }

  private static boolean ordered(final char a, final char b, final boolean ascending) {
    return ascending ? a <= b : a >= b;
  }

  private static final class Band {
    private final String mRaw;
    private final BitSet mTies;

    private Band(final String raw, final BitSet ties) {
      mRaw = raw;
      mTies = (BitSet) ties.clone();
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Band)) {
        return false;
      }
      final Band that = (Band) obj;
      return mRaw.equals(that.mRaw) && mTies.equals(that.mTies);
    }

    @Override
    public int hashCode() {
      return 31 * mRaw.hashCode() + mTies.hashCode();
    }
  }

  private static final class PrefixCounts {
    private final String[] mScores;
    private final Z[] mCumulative;

    private PrefixCounts(final Map<String, Z> counts) {
      mScores = counts.keySet().toArray(new String[0]);
      Arrays.sort(mScores);
      mCumulative = new Z[mScores.length + 1];
      mCumulative[0] = Z.ZERO;
      for (int i = 0; i < mScores.length; ++i) {
        mCumulative[i + 1] = mCumulative[i].add(counts.get(mScores[i]));
      }
    }

    private String extreme(final boolean ascending) {
      return mScores[ascending ? 0 : mScores.length - 1];
    }

    private Z contributing(final String score, final boolean ascending) {
      int lo = 0;
      int hi = mScores.length;
      while (lo < hi) {
        final int mid = (lo + hi) >>> 1;
        final int cmp = mScores[mid].compareTo(score);
        if (cmp < 0 || (ascending && cmp == 0)) {
          lo = mid + 1;
        } else {
          hi = mid;
        }
      }
      return ascending ? mCumulative[lo] : mCumulative[mScores.length].subtract(mCumulative[lo]);
    }
  }

  private static final class Seed {
    private final String mRaw;
    private final String mScores;
    private final char mLastUpper;

    private Seed(final String raw, final String scores, final char lastUpper) {
      mRaw = raw;
      mScores = scores;
      mLastUpper = lastUpper;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Seed)) {
        return false;
      }
      final Seed that = (Seed) obj;
      return mLastUpper == that.mLastUpper && mRaw.equals(that.mRaw) && mScores.equals(that.mScores);
    }

    @Override
    public int hashCode() {
      return (31 * mRaw.hashCode() + mScores.hashCode()) * 31 + mLastUpper;
    }
  }

  private final class Strip {
    private final int mWidth;
    private final boolean mRowOrder;
    private final boolean mColumnOrder;
    private final ArrayList<Z> mTotals = new ArrayList<>();
    private Map<Band, Map<String, Z>> mCounts;

    private Strip(final int width, final boolean transpose) {
      mWidth = width;
      mRowOrder = transpose ? mColumnsAscending : mRowsAscending;
      mColumnOrder = transpose ? mRowsAscending : mColumnsAscending;
    }

    private void add(final Map<Band, Map<String, Z>> target, final Band key, final String scores, final Z count) {
      target.computeIfAbsent(key, k -> new HashMap<>()).merge(scores, count, Z::add);
    }

    private Map<Band, Map<String, Z>> start() {
      Map<Seed, Z> states = new HashMap<>();
      for (char a = 0; a < mAlphabet; ++a) {
        for (char c = 0; c < mAlphabet; ++c) {
          states.put(new Seed(String.valueOf(c), "", a), Z.ONE);
        }
      }
      for (int col = 1; col < mWidth; ++col) {
        final Map<Seed, Z> next = new HashMap<>();
        for (final Map.Entry<Seed, Z> e : states.entrySet()) {
          final Seed seed = e.getKey();
          final char previous = seed.mScores.isEmpty() ? 0 : seed.mScores.charAt(col - 2);
          for (char b = 0; b < mAlphabet; ++b) {
            for (char d = 0; d < mAlphabet; ++d) {
              final char s = tile(seed.mLastUpper, b, seed.mRaw.charAt(col - 1), d);
              if (col == 1 || ordered(previous, s, mColumnOrder)) {
                next.merge(new Seed(seed.mRaw + d, seed.mScores + s, b), e.getValue(), Z::add);
              }
            }
          }
        }
        states = next;
      }
      final Map<Band, Map<String, Z>> target = new HashMap<>();
      for (final Map.Entry<Seed, Z> e : states.entrySet()) {
        final Seed seed = e.getKey();
        final BitSet ties = new BitSet();
        for (int j = 1; j < seed.mScores.length(); ++j) {
          if (seed.mScores.charAt(j - 1) == seed.mScores.charAt(j)) {
            ties.set(j - 1);
          }
        }
        add(target, new Band(seed.mRaw, ties), seed.mScores, e.getValue());
      }
      return target;
    }

    private void extend(final Band before, final PrefixCounts previous, final char[] row,
                        final char[] scores, final BitSet ties, final boolean decided, final int col,
                        final Map<Band, Map<String, Z>> target) {
      if (col == mWidth) {
        final String word = new String(scores);
        final Z count = previous.contributing(word, mRowOrder);
        if (!count.isZero()) {
          add(target, new Band(new String(row), ties), word, count);
        }
        return;
      }
      final String limit = previous.extreme(mRowOrder);
      final int j = col - 1;
      for (char x = 0; x < mAlphabet; ++x) {
        final char s = tile(before.mRaw.charAt(col - 1), before.mRaw.charAt(col), row[col - 1], x);
        if (!decided && !ordered(limit.charAt(j), s, mRowOrder)) {
          continue;
        }
        final boolean constrained = j > 0 && before.mTies.get(j - 1);
        if (constrained && !ordered(scores[j - 1], s, mColumnOrder)) {
          continue;
        }
        final boolean strictColumn = constrained && scores[j - 1] != s;
        if (strictColumn) {
          ties.clear(j - 1);
        }
        row[col] = x;
        scores[j] = s;
        extend(before, previous, row, scores, ties, decided || limit.charAt(j) != s, col + 1, target);
        if (strictColumn) {
          ties.set(j - 1);
        }
      }
    }

    private void advance() {
      final Map<Band, Map<String, Z>> target = new HashMap<>();
      final char[] row = new char[mWidth];
      final char[] scores = new char[mWidth - 1];
      for (final Map.Entry<Band, Map<String, Z>> e : mCounts.entrySet()) {
        final PrefixCounts sums = new PrefixCounts(e.getValue());
        final BitSet ties = (BitSet) e.getKey().mTies.clone();
        for (char x = 0; x < mAlphabet; ++x) {
          row[0] = x;
          extend(e.getKey(), sums, row, scores, ties, false, 1, target);
        }
      }
      mCounts = target;
    }

    private Z count(final int height) {
      final int rows = height - 1;
      while (mTotals.size() < rows) {
        if (mCounts == null) {
          mCounts = start();
        } else {
          advance();
        }
        Z sum = Z.ZERO;
        for (final Map<String, Z> group : mCounts.values()) {
          for (final Z n : group.values()) {
            sum = sum.add(n);
          }
        }
        mTotals.add(sum);
      }
      return mTotals.get(rows - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    if (width < 2) {
      return Z.valueOf(mAlphabet).pow((long) n * k);
    }
    final boolean transpose = n < k;
    return (transpose ? mTransposed : mForward)
      .computeIfAbsent(width, w -> new Strip(w, transpose)).count(Math.max(n, k));
  }
}
