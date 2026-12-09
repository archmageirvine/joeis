package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.LongStream;

import irvine.math.z.Z;

/**
 * Counts strips in which adjacent 2 by 2 blocks differ by one in a linear
 * statistic of their four sorted entries.
 * @author Gregory Morse
 */
public class AdjacentRankedBlockSequence extends AbstractSequence {

  private static final int CACHED_WORDS = 1 << 20;
  private final int mWidth;
  private final int mAlphabet;
  private final int mRows;
  private final int mScoreBase;
  private final long mSpan;
  private final int[][] mScores;
  private final int[] mReverse;
  private final Map<Long, long[]> mSuccessors = new HashMap<>();
  private int mCached = 0;
  private Map<Long, Z> mCounts = null;

  /**
   * Construct the sequence, starting with a strip of height two.
   * @param width strip width
   * @param alphabet number of nonnegative values
   * @param minimum coefficient of the minimum
   * @param lower coefficient of the lower median
   * @param upper coefficient of the upper median
   * @param maximum coefficient of the maximum
   */
  public AdjacentRankedBlockSequence(final int width, final int alphabet,
                                     final int minimum, final int lower, final int upper, final int maximum) {
    super(1);
    if (width < 2 || alphabet < 1 || alphabet > Long.SIZE) {
      throw new IllegalArgumentException();
    }
    mWidth = width;
    mAlphabet = alphabet;
    mRows = Z.valueOf(alphabet).pow(width).intValueExact();
    final int[] coefficients = {minimum, lower, upper, maximum};
    final int low = (alphabet - 1) * Arrays.stream(coefficients).filter(v -> v < 0).sum();
    final int high = (alphabet - 1) * Arrays.stream(coefficients).filter(v -> v > 0).sum();
    mScoreBase = high - low + 1;
    mSpan = Z.valueOf(mScoreBase).pow(width - 1).longValueExact();
    Math.multiplyExact(mRows, mSpan);
    mReverse = new int[mRows];
    for (int k = 0; k < mRows; ++k) {
      mReverse[k] = (int) reverse(k, alphabet, width);
    }
    mScores = new int[alphabet * alphabet * alphabet][alphabet];
    final int[] block = new int[4];
    for (int a = 0; a < alphabet; ++a) {
      for (int b = 0; b < alphabet; ++b) {
        for (int c = 0; c < alphabet; ++c) {
          for (int d = 0; d < alphabet; ++d) {
            block[0] = a;
            block[1] = b;
            block[2] = c;
            block[3] = d;
            mScores[index(a, b, c)][d] = EqualRankedBlockSequence.score(block, coefficients) - low;
          }
        }
      }
    }
  }

  private int index(final int a, final int b, final int c) {
    return (a * mAlphabet + b) * mAlphabet + c;
  }

  private static long reverse(long n, final int base, final int length) {
    long result = 0;
    for (int k = 0; k < length; ++k, n /= base) {
      result = base * result + n % base;
    }
    return result;
  }

  private static int[] digits(long n, final int base, final int length) {
    final int[] result = new int[length];
    for (int k = length - 1; k >= 0; --k, n /= base) {
      result[k] = (int) (n % base);
    }
    return result;
  }

  private long representative(final int row, final long scores) {
    final int other = mReverse[row];
    if (row < other) {
      return row * mSpan + scores;
    }
    final long reversed = reverse(scores, mScoreBase, mWidth - 1);
    return other * mSpan + (row == other ? Math.min(scores, reversed) : reversed);
  }

  private final class Transition {
    private final int[] mTop;
    private final int[] mAbove;
    private final LongStream.Builder mOut = LongStream.builder();

    private Transition(final int row, final long profile) {
      mTop = digits(row, mAlphabet, mWidth);
      mAbove = profile < 0 ? null : digits(profile, mScoreBase, mWidth - 1);
    }

    private void extend(final int col, final int last, final int row, final long profile, final int left) {
      if (col == mWidth) {
        mOut.add(representative(row, profile));
      } else {
        final int[] scores = mScores[index(mTop[col - 1], mTop[col], last)];
        for (int cell = 0; cell < mAlphabet; ++cell) {
          final int score = scores[cell];
          if ((col == 1 || Math.abs(score - left) == 1)
              && (mAbove == null || Math.abs(score - mAbove[col - 1]) == 1)) {
            extend(col + 1, cell, row * mAlphabet + cell, profile * mScoreBase + score, score);
          }
        }
      }
    }

    private long[] nextRows() {
      for (int cell = 0; cell < mAlphabet; ++cell) {
        extend(1, cell, cell, 0, 0);
      }
      return mOut.build().toArray();
    }
  }

  private long[] successors(final long state) {
    final long[] saved = mSuccessors.get(state);
    if (saved != null) {
      return saved;
    }
    final long[] next = new Transition((int) (state / mSpan), state % mSpan).nextRows();
    if (next.length <= CACHED_WORDS - mCached - 8) {
      mSuccessors.put(state, next);
      mCached += next.length + 8;
    }
    return next;
  }

  @Override
  public Z next() {
    final Map<Long, Z> counts = new HashMap<>();
    if (mCounts == null) {
      for (int row = 0; row < mRows; ++row) {
        for (final long state : new Transition(row, -1).nextRows()) {
          counts.merge(state, Z.ONE, Z::add);
        }
      }
    } else {
      // Reflection preserves both adjacency rules, so all members of an
      // orbit have the same multiplicities of successor orbits.
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        for (final long state : successors(e.getKey())) {
          counts.merge(state, e.getValue(), Z::add);
        }
      }
    }
    mCounts = counts;
    Z total = Z.ZERO;
    for (final Z count : counts.values()) {
      total = total.add(count);
    }
    return total;
  }
}
