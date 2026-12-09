package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts finite-alphabet arrays with nondecreasing scores of consecutive 3 by 3 blocks.
 * @author Gregory Morse
 */
public class MonotoneThreeByThreeScoreArray extends UpperLeftTriangle {

  private static final int[][] LINES = {{3, 4, 5}, {1, 4, 7}, {0, 4, 8}, {2, 4, 6}};
  private static final int MAX_CACHED_ROWS = 1 << 15;
  private static final int MAX_CACHED_EDGES = 1 << 20;

  private final int mQ;
  private final int mTriples;
  private final boolean mAntidiagonal;
  private final int[] mScores;
  private final int[] mTransposed;
  private final int mBase;
  private final Map<Integer, Strip> mSmall = new HashMap<>();
  private final Map<Integer, Map<Integer, Z>> mLargeValues = new HashMap<>();
  private Strip mLarge;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero, from 2 through 4
   * @param antidiagonal also require nondecreasing scores toward the southwest
   * @param terms signed score codes: 1 to 16 select minimum, median, maximum or
   * sum on the central row, central column, diagonal or antidiagonal, in that order;
   * 17 selects the sum of all nine entries
   */
  public MonotoneThreeByThreeScoreArray(final int offset, final int row, final int col,
                                      final int alphabet, final boolean antidiagonal, final int... terms) {
    super(offset, row, col, -1);
    if (alphabet < 2 || alphabet > 4 || terms.length == 0) {
      throw new IllegalArgumentException();
    }
    for (final int term : terms) {
      if (term == 0 || term < -17 || term > 17) {
        throw new IllegalArgumentException();
      }
    }
    mQ = alphabet;
    mTriples = mQ * mQ * mQ;
    mAntidiagonal = antidiagonal;
    mScores = new int[mTriples * mTriples * mTriples];
    mTransposed = new int[mScores.length];
    final int[] block = new int[9];
    int lo = 0;
    int hi = 0;
    for (int n = 0; n < mScores.length; ++n) {
      int t = n;
      int transposed = 0;
      for (int i = block.length - 1; i >= 0; --i) {
        block[i] = t % mQ;
        t /= mQ;
      }
      for (int c = 0; c < 3; ++c) {
        for (int r = 0; r < 3; ++r) {
          transposed = transposed * mQ + block[3 * r + c];
        }
      }
      final int s = score(block, terms);
      mScores[n] = s;
      mTransposed[transposed] = s;
      lo = Math.min(lo, s);
      hi = Math.max(hi, s);
    }
    for (int n = 0; n < mScores.length; ++n) {
      mScores[n] -= lo;
      mTransposed[n] -= lo;
    }
    mBase = hi - lo + 1;
    hasRAM(true);
  }

  private static int score(final int[] block, final int[] terms) {
    int s = 0;
    for (final int term : terms) {
      final int k = Math.abs(term) - 1;
      if (k == 16) {
        int sum = 0;
        for (final int value : block) {
          sum += value;
        }
        s += Integer.signum(term) * sum;
      } else {
        final int[] line = LINES[k / 4];
        final int a = block[line[0]];
        final int b = block[line[1]];
        final int c = block[line[2]];
        final int min = Math.min(a, Math.min(b, c));
        final int max = Math.max(a, Math.max(b, c));
        final int sum = a + b + c;
        final int statistic = switchScore(k & 3, min, max, sum);
        s += Integer.signum(term) * statistic;
      }
    }
    return s;
  }

  private static int switchScore(final int type, final int min, final int max, final int sum) {
    switch (type) {
      case 0:
        return min;
      case 1:
        return sum - min - max;
      case 2:
        return max;
      default:
        return sum;
    }
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final boolean mTranspose;
    private final long[] mPowers;
    private final long[] mScorePowers;
    private final long mRows;
    private final long mProfiles;
    private final long mStep;
    private final int mLaneBits;
    private final int mProfileBits;
    private final long mGuards;
    private final long mAntiGuards;
    private final int[] mLookup;
    private final Map<Long, long[]> mCandidates;
    private int mCachedEdges;
    private boolean mCacheFull;
    private Map<Long, Z> mCounts;
    private int mHeight;

    private Strip(final int width, final boolean transpose) {
      super(1);
      mWidth = width;
      mTranspose = transpose;
      mLookup = transpose ? mTransposed : mScores;
      mPowers = new long[width + 1];
      mScorePowers = new long[width - 1];
      mPowers[0] = 1;
      mScorePowers[0] = 1;
      for (int i = 1; i < mPowers.length; ++i) {
        mPowers[i] = Math.multiplyExact(mPowers[i - 1], mQ);
      }
      mRows = mPowers[width];
      mLaneBits = 33 - Integer.numberOfLeadingZeros(mBase - 1);
      mProfileBits = mLaneBits * (width - 2);
      final int rowBits = Long.SIZE - Long.numberOfLeadingZeros(mRows - 1);
      mCandidates = mRows <= 512 && 2L * rowBits + mProfileBits < Long.SIZE - 1 ? new HashMap<>() : null;
      mStep = mCandidates == null ? mBase : 1L << mLaneBits;
      for (int i = 1; i < mScorePowers.length; ++i) {
        mScorePowers[i] = Math.multiplyExact(mScorePowers[i - 1], mStep);
      }
      mProfiles = mScorePowers[width - 2];
      Math.multiplyExact(Math.multiplyExact(mRows, mRows), mProfiles);
      mGuards = mCandidates == null ? 0 : (mProfiles - 1) / (mStep - 1) * (mStep >>> 1);
      mAntiGuards = mGuards & ~(mStep >>> 1);
    }

    private int score(final int a, final int b, final int c) {
      return mLookup[(a * mTriples + b) * mTriples + c];
    }

    private void start(final Map<Long, Z> out, final int col, final long a, final long b, final long c,
                       final long profile, final int last) {
      if (col == mWidth) {
        out.merge((b * mRows + c) * mProfiles + profile, Z.ONE, Z::add);
        return;
      }
      for (int x = 0; x < mQ; ++x) {
        final long top = a * mQ + x;
        for (int y = 0; y < mQ; ++y) {
          final long middle = b * mQ + y;
          for (int z = 0; z < mQ; ++z) {
            final long bottom = c * mQ + z;
            if (col < 2) {
              start(out, col + 1, top, middle, bottom, 0, 0);
            } else {
              final int s = score((int) (top % mTriples), (int) (middle % mTriples), (int) (bottom % mTriples));
              if (s >= last) {
                start(out, col + 1, top, middle, bottom, profile * mStep + s, s);
              }
            }
          }
        }
      }
    }

    private int choices(final long[] out, final int size, final int col, final long a, final long b,
                        final long c, final long profile, final int last) {
      if (col == mWidth) {
        out[size] = (b * mRows + c) * mProfiles + profile;
        return size + 1;
      }
      final int right = mWidth - 1 - col;
      int used = size;
      for (int z = 0; z < mQ; ++z) {
        final long bottom = c * mQ + z;
        if (col < 2) {
          used = choices(out, used, col + 1, a, b, bottom, 0, 0);
        } else {
          final int s = score(a, b, bottom, right);
          if (s >= last) {
            used = choices(out, used, col + 1, a, b, bottom, profile * mStep + s, s);
          }
        }
      }
      return used;
    }

    private long[] candidates(final long pair) {
      final long[] list = new long[(int) mRows];
      return Arrays.copyOf(list, choices(list, 0, 0, pair / mRows, pair % mRows, 0, 0, 0));
    }

    private long[] cachedCandidates(final long pair) {
      long[] choices = mCandidates.get(pair);
      if (choices == null && !mCacheFull) {
        choices = candidates(pair);
        if (mCachedEdges + choices.length <= MAX_CACHED_EDGES && mCandidates.size() < MAX_CACHED_ROWS) {
          mCandidates.put(pair, choices);
          mCachedEdges += choices.length;
        } else {
          mCacheFull = true;
        }
      }
      return choices;
    }

    private int score(final long a, final long b, final long bottom, final int right) {
      return score((int) (a / mPowers[right] % mTriples), (int) (b / mPowers[right] % mTriples),
        (int) (bottom % mTriples));
    }

    // Each score occupies a lane with a guard bit. Subtraction cannot
    // borrow across lanes; it keeps a guard bit iff that lane satisfies >=.
    private boolean compatible(final long prior, final long profile) {
      if ((((profile | mGuards) - prior) & mGuards) != mGuards) {
        return false;
      }
      if (!mAntidiagonal) {
        return true;
      }
      final long preceding = prior << mLaneBits & (mProfiles - 1);
      final long diff = mTranspose ? (preceding | mGuards) - profile : (profile | mGuards) - preceding;
      return (diff & mAntiGuards) == mAntiGuards;
    }

    private void extend(final Map<Long, Z> out, final Z count, final int col, final long a, final long b,
                        final long c, final long prior, final long profile) {
      if (col == mWidth) {
        out.merge((b * mRows + c) * mProfiles + profile, count, Z::add);
        return;
      }
      final int right = mWidth - 1 - col;
      for (int z = 0; z < mQ; ++z) {
        final long bottom = c * mQ + z;
        if (col < 2) {
          extend(out, count, col + 1, a, b, bottom, prior, 0);
        } else {
          final int s = score(a, b, bottom, right);
          if (s >= profile % mStep && s >= prior / mScorePowers[right] % mStep) {
            if (mAntidiagonal && right > 0) {
              final long preceding = prior / mScorePowers[right - 1] % mStep;
              if (mTranspose ? s > preceding : s < preceding) {
                continue;
              }
            }
            extend(out, count, col + 1, a, b, bottom, prior, profile * mStep + s);
          }
        }
      }
    }

    @Override
    protected Z computeNext() {
      if (++mHeight < 3) {
        return Z.valueOf(mQ).pow((long) mWidth * mHeight);
      }
      final Map<Long, Z> out = new HashMap<>();
      if (mCounts == null) {
        start(out, 0, 0, 0, 0, 0, 0);
      } else {
        for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
          final long k = e.getKey();
          final long rows = mCandidates == null ? k / mProfiles : k >>> mProfileBits;
          final long prior = mCandidates == null ? k % mProfiles : k & (mProfiles - 1);
          final long[] candidates = mCandidates == null ? null : cachedCandidates(rows);
          if (candidates == null) {
            extend(out, e.getValue(), 0, rows / mRows, rows % mRows, 0, prior, 0);
          } else {
            for (final long to : candidates) {
              if (compatible(prior, to & (mProfiles - 1))) {
                out.merge(to, e.getValue(), Z::add);
              }
            }
          }
        }
      }
      mCounts = out;
      Z total = Z.ZERO;
      for (final Z n : out.values()) {
        total = total.add(n);
      }
      return total;
    }
  }

  // The uncompressed search is also exact when a packed state cannot fit.
  private Z uncompressed(final int[][] board, final int[][] scores, final int r, final int c) {
    if (r == board.length) {
      return Z.ONE;
    }
    Z n = Z.ZERO;
    for (int z = 0; z < mQ; ++z) {
      board[r][c] = z;
      if (r >= 2 && c >= 2) {
        int k = 0;
        for (int i = r - 2; i <= r; ++i) {
          for (int j = c - 2; j <= c; ++j) {
            k = k * mQ + board[i][j];
          }
        }
        final int s = mScores[k];
        if ((c > 2 && s < scores[r][c - 1])
          || (r > 2 && (s < scores[r - 1][c]
            || mAntidiagonal && c + 1 < board[r].length && s < scores[r - 1][c + 1]))) {
          continue;
        }
        scores[r][c] = s;
      }
      n = n.add(c + 1 == board[r].length ? uncompressed(board, scores, r + 1, 0) : uncompressed(board, scores, r, c + 1));
    }
    return n;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final boolean transpose = n < k;
    final int width = Math.min(n, k);
    final int height = Math.max(n, k);
    if (width < 3 || mBase == 1) {
      return Z.valueOf(mQ).pow((long) width * height);
    }
    final int key = 2 * width + (transpose ? 1 : 0);
    try {
      if (width <= (mQ == 2 ? 6 : 4)) {
        return mSmall.computeIfAbsent(key, v -> new Strip(width, transpose)).a(height);
      }
      return mLargeValues.computeIfAbsent(key, v -> new HashMap<>()).computeIfAbsent(height, h -> {
        if (mLarge == null || mLarge.mWidth != width || mLarge.mTranspose != transpose) {
          mLarge = new Strip(width, transpose);
        }
        return mLarge.a(h);
      });
    } catch (final ArithmeticException tooWide) {
      return uncompressed(new int[n][k], new int[n][k], 0, 0);
    }
  }
}
