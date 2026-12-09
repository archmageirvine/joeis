package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts arrays with nondecreasing or unequal neighboring 3 by 3 sums.
 * A row can be replaced by its weighted vector of length-three sums.
 * @author Gregory Morse
 */
public class MonotoneSquareSumArray extends MonotoneThreeByThreeScoreArray {

  private static final int LANE = 6;

  private final int mQ;
  private final boolean mDistinct;
  private final boolean mHalf;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero, from 2 through 4
   */
  public MonotoneSquareSumArray(final int offset, final int row, final int col, final int alphabet) {
    this(offset, row, col, alphabet, false, false);
  }

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero, from 2 through 4
   * @param distinct require unequal instead of nondecreasing adjacent scores
   * @param half count up to simultaneous color complementation
   */
  public MonotoneSquareSumArray(final int offset, final int row, final int col, final int alphabet,
                                final boolean distinct, final boolean half) {
    super(offset, row, col, alphabet, false, 17);
    if (half && (!distinct || (alphabet & 1) != 0)) {
      throw new IllegalArgumentException();
    }
    mQ = alphabet;
    mDistinct = distinct;
    mHalf = half;
  }

  private boolean fits(final long left, final long right, final long guards) {
    if (mDistinct) {
      // The guard remains set exactly when the corresponding XOR lane was nonzero.
      return ((((left ^ right) | guards) - (guards >>> (LANE - 1))) & guards) == guards;
    }
    return (((right | guards) - left) & guards) == guards;
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final int mSize;
    private final int mPairs;
    private final Z[] mWeights;
    private final long[][] mHorizontal;
    private final long[][] mVertical;
    private final Z[][] mCounts;
    private final int[][] mActive;
    private final int[] mCanonical;
    private int mTurn;
    private int mUsed;
    private int mHeight;

    private Strip(final int width, final int words) {
      super(1);
      mWidth = width;
      final Map<Long, Integer> weights = new HashMap<>();
      for (int i = 0; i < words; ++i) {
        int t = i;
        long vector = 0;
        for (int c = 0; c < width - 2; ++c) {
          final int s = t % mQ + t / mQ % mQ + t / (mQ * mQ) % mQ;
          vector |= (long) s << (LANE * c);
          t /= mQ;
        }
        weights.merge(vector, 1, Integer::sum);
      }
      final List<Long> profiles = new ArrayList<>(weights.keySet());
      mSize = profiles.size();
      mPairs = mSize * mSize;
      mWeights = new Z[mSize];
      final int wordsPerSet = (mSize + Long.SIZE - 1) / Long.SIZE;
      mHorizontal = new long[mPairs][wordsPerSet];
      mVertical = new long[mSize][wordsPerSet];
      mCounts = new Z[2][mPairs * mSize];
      mActive = new int[2][mPairs * mSize];
      long guards = 0;
      for (int c = 0; c < width - 2; ++c) {
        guards = guards << LANE | 1L << (LANE - 1);
      }
      final long shortGuards = guards >>> LANE;
      final long shortMask = (1L << (LANE * (width - 3))) - 1;
      mCanonical = mDistinct ? orbits(profiles, guards) : null;
      for (int a = 0; a < mSize; ++a) {
        final long va = profiles.get(a);
        mWeights[a] = Z.valueOf(weights.get(va));
        for (int b = 0; b < mSize; ++b) {
          final long vb = profiles.get(b);
          if (fits(va, vb, guards)) {
            mVertical[a][b / Long.SIZE] |= 1L << (b % Long.SIZE);
          }
          final long[] options = mHorizontal[a * mSize + b];
          for (int c = 0; c < mSize; ++c) {
            final long sums = va + vb + profiles.get(c);
            if (fits(sums & shortMask, sums >>> LANE, shortGuards)) {
              options[c / Long.SIZE] |= 1L << (c % Long.SIZE);
            }
          }
        }
      }
    }

    private int[] orbits(final List<Long> profiles, final long guards) {
      final Map<Long, Integer> index = new HashMap<>();
      for (int i = 0; i < mSize; ++i) {
        index.put(profiles.get(i), i);
      }
      final long maximum = (guards >>> (LANE - 1)) * (3 * (mQ - 1));
      final int[] complement = new int[mSize];
      final int[] mirror = new int[mSize];
      final int[] both = new int[mSize];
      for (int i = 0; i < mSize; ++i) {
        long row = profiles.get(i);
        complement[i] = index.get(maximum - row);
        long reversed = 0;
        for (int c = 0; c < mWidth - 2; ++c) {
          reversed = (reversed << LANE) | (row & ((1L << LANE) - 1));
          row >>>= LANE;
        }
        mirror[i] = index.get(reversed);
        both[i] = index.get(maximum - reversed);
      }
      final int[] result = new int[mPairs * mSize];
      for (int a = 0; a < mSize; ++a) {
        for (int b = 0; b < mSize; ++b) {
          for (int c = 0; c < mSize; ++c) {
            final int k = key(a, b, c);
            final int flipped = key(complement[a], complement[b], complement[c]);
            final int reflected = key(mirror[a], mirror[b], mirror[c]);
            final int combined = key(both[a], both[b], both[c]);
            result[k] = Math.min(Math.min(k, flipped), Math.min(reflected, combined));
          }
        }
      }
      return result;
    }

    private int key(final int a, final int b, final int c) {
      return (a * mSize + b) * mSize + c;
    }

    private int put(final int[] active, final Z[] counts, final int used, final int key, final Z weight) {
      final int to = mCanonical == null ? key : mCanonical[key];
      if (counts[to] == null) {
        counts[to] = weight;
        active[used] = to;
        return used + 1;
      }
      counts[to] = counts[to].add(weight);
      return used;
    }

    private int seed(final int[] active, final Z[] counts) {
      int used = 0;
      for (int pair = 0; pair < mPairs; ++pair) {
        final long[] horizontal = mHorizontal[pair];
        final Z weight = mWeights[pair / mSize].multiply(mWeights[pair % mSize]);
        for (int chunk = 0; chunk < horizontal.length; ++chunk) {
          for (long bits = horizontal[chunk]; bits != 0; bits &= bits - 1) {
            final int c = chunk * Long.SIZE + Long.numberOfTrailingZeros(bits);
            final int key = pair * mSize + c;
            used = put(active, counts, used, key, weight.multiply(mWeights[c]));
          }
        }
      }
      return used;
    }

    private int advance(final int[] active, final Z[] counts) {
      int used = 0;
      for (int i = 0; i < mUsed; ++i) {
        final int key = mActive[mTurn][i];
        final Z weight = mCounts[mTurn][key];
        mCounts[mTurn][key] = null;
        final int pair = key % mPairs;
        final long[] horizontal = mHorizontal[pair];
        final long[] vertical = mVertical[key / mPairs];
        for (int chunk = 0; chunk < horizontal.length; ++chunk) {
          for (long bits = horizontal[chunk] & vertical[chunk]; bits != 0; bits &= bits - 1) {
            final int c = chunk * Long.SIZE + Long.numberOfTrailingZeros(bits);
            final int to = pair * mSize + c;
            final Z n = Z.ONE.equals(mWeights[c]) ? weight : weight.multiply(mWeights[c]);
            used = put(active, counts, used, to, n);
          }
        }
      }
      return used;
    }

    @Override
    protected Z computeNext() {
      if (++mHeight < 3) {
        return Z.valueOf(mQ).pow((long) mWidth * mHeight);
      }
      final int turn = 1 - mTurn;
      final int[] active = mActive[turn];
      final Z[] counts = mCounts[turn];
      mUsed = mHeight == 3 ? seed(active, counts) : advance(active, counts);
      mTurn = turn;
      Z total = Z.ZERO;
      for (int i = 0; i < mUsed; ++i) {
        total = total.add(counts[active[i]]);
      }
      return total;
    }
  }

  private Z literal(final int[][] board, final int[][] sums, final int r, final int c) {
    if (r == board.length) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int value = 0; value < mQ; ++value) {
      board[r][c] = value;
      if (r >= 2 && c >= 2) {
        int sum = 0;
        for (int i = r - 2; i <= r; ++i) {
          for (int j = c - 2; j <= c; ++j) {
            sum += board[i][j];
          }
        }
        if (c > 2 && sum == sums[r][c - 1] || r > 2 && sum == sums[r - 1][c]) {
          continue;
        }
        sums[r][c] = sum;
      }
      total = total.add(c + 1 == board[r].length ? literal(board, sums, r + 1, 0) : literal(board, sums, r, c + 1));
    }
    return total;
  }

  private Z fallback(final int n, final int k) {
    return mDistinct ? literal(new int[n][k], new int[n][k], 0, 0) : super.matrixElement(n, k);
  }

  private Z count(final int n, final int k) {
    final int width = Math.min(n, k);
    if (width < 3) {
      return Z.valueOf(mQ).pow((long) n * k);
    }
    if (width > 7) {
      return fallback(n, k);
    }
    int rows = 1;
    for (int c = 0; c < width; ++c) {
      rows *= mQ;
    }
    if (rows > 128) {
      return fallback(n, k);
    }
    final int words = rows;
    return mStrips.computeIfAbsent(width, w -> new Strip(w, words)).a(Math.max(n, k));
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Z total = count(n, k);
    if (mHalf && total.isOdd()) {
      throw new ArithmeticException("Complementation cannot leave an unpaired grid");
    }
    return mHalf ? total.divide2() : total;
  }
}
