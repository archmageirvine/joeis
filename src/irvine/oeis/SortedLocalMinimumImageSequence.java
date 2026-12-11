package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Counts distinct local-minimum images of lexicographically sorted strips.
 * @author Gregory Morse
 */
public class SortedLocalMinimumImageSequence extends Sequence1 {

  private static final int CACHED_EDGES = 1000000;
  private static final int MAX_PACKED_FRONTIER = 1000000;
  private static final int MAX_THRESHOLD_BITS = 21;

  private static final class Frontier {
    private final long[] mInputs;
    private final int mHash;
    private int mEndings;
    private int[] mFollowers;
    private Z mCount;
    private Z mNext;

    private Frontier(final long[] inputs) {
      mInputs = inputs;
      mHash = Arrays.hashCode(inputs);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object other) {
      return other instanceof Frontier && Arrays.equals(mInputs, ((Frontier) other).mInputs);
    }
  }

  private final int mWidth;
  private final int mAlphabet;
  private final Directions mDirections;
  private final boolean mRowsUp;
  private final boolean mColsUp;
  private final boolean mMirror;
  private final int mWords;
  private final int mWordBits;
  private final int mWordMask;
  private final int mStateBits;
  private final long mStateMask;
  private final int mColumnMask;
  private final int[] mDigits;
  private final int[] mAbove;
  private final int[] mHere;
  private final int[] mBelow;
  private final int[] mThresholds;
  private final int[] mWordByThresholds;
  private final int[] mStrict;
  private final int[] mWrong;
  private final int[] mNeverWrong;
  private final Map<Frontier, Integer> mLookup = new HashMap<>();
  private final Map<Long, long[]> mTransitionCache = new HashMap<>();
  private final List<Frontier> mFrontiers = new ArrayList<>();
  private long[] mBuffer = new long[0];
  private int mCachedEdges;
  private int mN;
  private int mComputed;

  /**
   * Construct the counts for a fixed strip and prescribed sort orders.
   * @param width strip width
   * @param alphabet number of ordered colors
   * @param dirs neighbor directions
   * @param rowsUp whether rows are lexicographically nondecreasing
   * @param colsUp whether columns are lexicographically nondecreasing
   * @param mirror reflect the neighborhood left-to-right
   */
  protected SortedLocalMinimumImageSequence(final int width, final int alphabet, final Directions dirs,
                                            final boolean rowsUp, final boolean colsUp, final boolean mirror) {
    if (width < 1 || alphabet < 2) {
      throw new IllegalArgumentException();
    }
    mWidth = width;
    mAlphabet = alphabet;
    mDirections = dirs;
    mRowsUp = rowsUp;
    mColsUp = colsUp;
    mMirror = mirror;
    int words = 1;
    for (int c = 0; c < width; ++c) {
      words = Math.multiplyExact(words, alphabet);
    }
    mWords = words;
    mWordBits = Integer.SIZE - Integer.numberOfLeadingZeros(words - 1);
    mStateBits = 2 * mWordBits + width - 1;
    if (mStateBits >= Long.SIZE) {
      throw new UnsupportedOperationException();
    }
    mStateMask = (1L << mStateBits) - 1;
    mWordMask = (1 << mWordBits) - 1;
    mColumnMask = (1 << (width - 1)) - 1;
    final int levelBits = Math.multiplyExact(width, alphabet - 1);
    final boolean thresholdMap = alphabet > 2 && levelBits <= MAX_THRESHOLD_BITS;
    mDigits = alphabet == 2 || thresholdMap ? null : new int[Math.multiplyExact(words, width)];
    mThresholds = thresholdMap ? new int[words] : null;
    mWordByThresholds = thresholdMap ? new int[1 << levelBits] : null;
    mAbove = new int[words];
    mHere = new int[words];
    mBelow = new int[words];
    final int[][] effects = {mAbove, mHere, mBelow};
    mStrict = new int[words];
    mWrong = new int[words];
    mNeverWrong = new int[words];
    final int[] digits = new int[width];
    for (int w = 0; w < words; ++w) {
      int n = w;
      for (int c = width - 1; c >= 0; --c) {
        digits[c] = n % alphabet;
        n /= alphabet;
      }
      if (mDigits != null) {
        System.arraycopy(digits, 0, mDigits, w * width, width);
      }
      if (thresholdMap) {
        int mask = 0;
        for (int c = 0; c < width; ++c) {
          for (int level = 0; level < digits[c]; ++level) {
            mask |= 1 << (level * width + c);
          }
        }
        mThresholds[w] = mask;
        mWordByThresholds[mask] = w;
      }
      for (int c = 0; c + 1 < width; ++c) {
        final int cmp = colsUp ? digits[c + 1] - digits[c] : digits[c] - digits[c + 1];
        if (cmp > 0) {
          mStrict[w] |= 1 << c;
        } else if (cmp < 0) {
          mWrong[w] |= 1 << c;
        }
      }
      for (int dy = -1; dy <= 1; ++dy) {
        int effect = 0;
        for (int c = 0; c < width; ++c) {
          int min = dy == 0 ? digits[c] : alphabet - 1;
          for (int dx = -1; dx <= 1; ++dx) {
            if (c + dx >= 0 && c + dx < width && dirs.includes(dy, mirror ? -dx : dx)) {
              min = Math.min(min, digits[c + dx]);
            }
          }
          effect = effect * alphabet + min;
        }
        effects[dy + 1][w] = effect;
      }
    }
    // Future input rows remain in one lexicographic interval. A column
    // comparison is irrelevant when no row in that interval can reverse it.
    int possiblyWrong = 0;
    for (int j = 0; j < words; ++j) {
      final int row = rowsUp ? words - j - 1 : j;
      possiblyWrong |= mWrong[row];
      mNeverWrong[row] = mColumnMask ^ possiblyWrong;
    }
  }

  private int minimum(final int a, final int b) {
    int value = 0;
    for (int c = 0; c < mWidth; ++c) {
      value = value * mAlphabet + Math.min(mDigits[a * mWidth + c], mDigits[b * mWidth + c]);
    }
    return value;
  }

  private int merge(final int a, final int b) {
    if (mAlphabet == 2) {
      return a & b;
    }
    // At every threshold, a pointwise minimum is set intersection.
    return mThresholds == null ? minimum(a, b) : mWordByThresholds[mThresholds[a] & mThresholds[b]];
  }

  private long encode(final int prev, final int row, final int fixed) {
    // The part of the next output contributed by these two rows
    // is all that remains relevant about the upper row.
    final int effect = merge(mAbove[prev], mHere[row]);
    return (((long) effect << mWordBits | row) << (mWidth - 1)) | fixed | mNeverWrong[row];
  }

  private long[] canonical(final long[] inputs) {
    // With equal last rows and partial output rows, a superset of
    // resolved column comparisons permits every continuation of a subset.
    int start = 0;
    int kept = 0;
    while (start < inputs.length) {
      final long pair = inputs[start] >>> (mWidth - 1);
      int end = start + 1;
      while (end < inputs.length && inputs[end] >>> (mWidth - 1) == pair) {
        ++end;
      }
      for (int i = start; i < end; ++i) {
        final long state = inputs[i];
        boolean dominated = false;
        // A proper superset of bits has a greater encoded value.
        for (int j = i + 1; j < end && !dominated; ++j) {
          dominated = (state | inputs[j]) == inputs[j];
        }
        if (!dominated) {
          inputs[kept++] = state;
        }
      }
      start = end;
    }
    return kept == inputs.length ? inputs : Arrays.copyOf(inputs, kept);
  }

  private int find(final Set<Long> states) {
    final long[] inputs = new long[states.size()];
    int k = 0;
    for (final long state : states) {
      inputs[k++] = state;
    }
    Arrays.sort(inputs);
    return find(inputs);
  }

  private int find(final long[] states) {
    final long[] inputs = canonical(states);
    final Frontier frontier = new Frontier(inputs);
    final Integer old = mLookup.get(frontier);
    if (old != null) {
      return old;
    }
    final BitSet ends = new BitSet(mWords);
    for (final long input : inputs) {
      final long pair = input >>> (mWidth - 1);
      ends.set((int) (pair >>> mWordBits));
    }
    frontier.mEndings = ends.cardinality();
    final int id = mFrontiers.size();
    mFrontiers.add(frontier);
    mLookup.put(frontier, id);
    return id;
  }

  private int[] ordinaryFollowers(final Frontier frontier) {
    // Keep every input frontier that can emit the given output row.
    final Map<Integer, Set<Long>> byImage = new HashMap<>();
    for (final long input : frontier.mInputs) {
      final int fixed = (int) input & mColumnMask;
      final long pair = input >>> (mWidth - 1);
      final int row = (int) pair & mWordMask;
      final int effect = (int) (pair >>> mWordBits);
      final int start = mRowsUp ? row : 0;
      final int end = mRowsUp ? mWords : row + 1;
      for (int below = start; below < end; ++below) {
        if ((mWrong[below] & ~fixed) == 0) {
          byImage.computeIfAbsent(merge(effect, mBelow[below]), k -> new HashSet<>()).add(encode(row, below, fixed | mStrict[below]));
        }
      }
    }
    final int[] transitions = new int[byImage.size()];
    int k = 0;
    for (final Set<Long> states : byImage.values()) {
      transitions[k++] = find(states);
    }
    return transitions;
  }

  private long[] emissions(final long input) {
    final long[] old = mTransitionCache.get(input);
    if (old != null) {
      return old;
    }
    final int fixed = (int) input & mColumnMask;
    final long pair = input >>> (mWidth - 1);
    final int row = (int) pair & mWordMask;
    final int effect = (int) (pair >>> mWordBits);
    final int first = mRowsUp ? row : 0;
    final int limit = mRowsUp ? mWords : row + 1;
    final long[] edges = new long[limit - first];
    int count = 0;
    for (int below = first; below < limit; ++below) {
      if ((mWrong[below] & ~fixed) == 0) {
        final long label = merge(effect, mBelow[below]);
        edges[count++] = (label << mStateBits) | encode(row, below, fixed | mStrict[below]);
      }
    }
    final long[] result = count == edges.length ? edges : Arrays.copyOf(edges, count);
    if (count <= CACHED_EDGES - mCachedEdges) {
      mTransitionCache.put(input, result);
      mCachedEdges += count;
    }
    return result;
  }

  private int[] followers(final Frontier frontier) {
    final long bound = (long) mWords * frontier.mInputs.length;
    if (mStateBits + mWordBits >= Long.SIZE || bound > MAX_PACKED_FRONTIER) {
      return ordinaryFollowers(frontier);
    }
    if (bound > mBuffer.length) {
      mBuffer = new long[(int) bound];
    }
    int length = 0;
    for (final long input : frontier.mInputs) {
      final long[] values = emissions(input);
      System.arraycopy(values, 0, mBuffer, length, values.length);
      length += values.length;
    }
    // Equal labels form one destination set, and the underlying states
    // are already ordered within each label.
    Arrays.sort(mBuffer, 0, length);
    final int[] transitions = new int[Math.min(length, mWords)];
    int k = 0;
    for (int first = 0; first < length;) {
      final long label = mBuffer[first] >>> mStateBits;
      int end = first + 1;
      while (end < length && (mBuffer[end] >>> mStateBits) == label) {
        ++end;
      }
      final long[] states = new long[end - first];
      for (int j = first; j < end; ++j) {
        states[j - first] = mBuffer[j] & mStateMask;
      }
      transitions[k++] = find(states);
      first = end;
    }
    return Arrays.copyOf(transitions, k);
  }

  private Z advance() {
    if (mFrontiers.isEmpty()) {
      final Set<Long> initial = new HashSet<>();
      for (int row = 0; row < mWords; ++row) {
        if (mWrong[row] == 0) {
          initial.add(encode(mWords - 1, row, mStrict[row]));
        }
      }
      final Frontier root = mFrontiers.get(find(initial));
      root.mCount = Z.ONE;
      return Z.valueOf(root.mEndings);
    }
    final int length = mFrontiers.size();
    for (int k = 0; k < length; ++k) {
      final Frontier from = mFrontiers.get(k);
      if (from.mCount != null) {
        if (from.mFollowers == null) {
          from.mFollowers = followers(from);
        }
        for (final int j : from.mFollowers) {
          final Frontier to = mFrontiers.get(j);
          to.mNext = to.mNext == null ? from.mCount : to.mNext.add(from.mCount);
        }
      }
    }
    Z total = Z.ZERO;
    for (final Frontier frontier : mFrontiers) {
      frontier.mCount = frontier.mNext;
      frontier.mNext = null;
      if (frontier.mCount != null) {
        total = total.add(frontier.mCount.multiply(frontier.mEndings));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN < mWidth) {
      final SortedLocalMinimumImageSequence other =
        new SortedLocalMinimumImageSequence(mN, mAlphabet, mDirections.transpose(), mColsUp, mRowsUp, mMirror);
      Z total = Z.ZERO;
      for (int k = 0; k < mWidth; ++k) {
        total = other.advance();
      }
      return total;
    }
    Z total = Z.ZERO;
    while (mComputed < mN) {
      total = advance();
      ++mComputed;
    }
    return total;
  }
}
