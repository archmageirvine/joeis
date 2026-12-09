package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts rectangles avoiding specified words or translated triples on selected axes.
 * @author Gregory Morse
 */
public class TranslatedPatternArray extends UpperLeftTriangle {

  private final int mAlphabet;
  private final int mDigits;
  private final int[][] mHorizontal;
  private final int[][] mVertical;
  private final int[][] mDiagonal;
  private final int[][] mAntidiagonal;
  private final int[][] mReversed;
  private final boolean mPairs;
  private final boolean mQuotient;
  private final Map<Integer, Strip> mForward = new HashMap<>();
  private final Map<Integer, Strip> mTransposed = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero, at most 16
   * @param axes directions H (east), V (south), D (southeast), A (southwest)
   * @param deltas pairs of differences from the first digit in each forbidden triple
   */
  public TranslatedPatternArray(final int offset, final int row, final int col, final int alphabet,
                                final String axes, final int[]... deltas) {
    this(offset, row, col, alphabet, false, false, translated(alphabet, axes, deltas));
  }

  /**
   * Construct the array using literal forbidden words.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero, at most 10
   * @param length common forbidden word length, 2 or 3
   * @param horizontal space-separated words read eastwards
   * @param vertical space-separated words read southwards
   * @param diagonal space-separated words read southeastwards
   * @param antidiagonal space-separated words read southwestwards
   */
  public TranslatedPatternArray(final int offset, final int row, final int col, final int alphabet,
                                final int length, final String horizontal, final String vertical,
                                final String diagonal, final String antidiagonal) {
    this(offset, row, col, alphabet, length, horizontal, vertical, diagonal, antidiagonal, false);
  }

  /**
   * Construct the array using literal forbidden words and a selected frontier representation.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero, at most 10
   * @param length common forbidden word length, 2 or 3
   * @param horizontal space-separated words read eastwards
   * @param vertical space-separated words read southwards
   * @param diagonal space-separated words read southeastwards
   * @param antidiagonal space-separated words read southwestwards
   * @param quotient whether to compress indistinguishable states for wider triples
   */
  public TranslatedPatternArray(final int offset, final int row, final int col, final int alphabet,
                                final int length, final String horizontal, final String vertical,
                                final String diagonal, final String antidiagonal, final boolean quotient) {
    this(offset, row, col, alphabet, length == 2, quotient, literal(alphabet, length, horizontal, vertical, diagonal, antidiagonal));
  }

  private static void checkAlphabet(final int alphabet) {
    if (alphabet < 1 || alphabet > Character.SIZE) {
      throw new IllegalArgumentException("The alphabet does not fit the digit mask");
    }
  }

  private TranslatedPatternArray(final int offset, final int row, final int col, final int alphabet,
                                 final boolean pairs, final boolean quotient, final int[][][] masks) {
    super(offset, row, col, -1);
    mAlphabet = alphabet;
    mDigits = (1 << alphabet) - 1;
    mPairs = pairs;
    mQuotient = quotient;
    mHorizontal = masks[0];
    mVertical = masks[1];
    mDiagonal = masks[2];
    mAntidiagonal = masks[3];
    mReversed = reverse(mAntidiagonal, alphabet, pairs);
    hasRAM(true);
  }

  private static int[][][] translated(final int alphabet, final String axes, final int[][] deltas) {
    checkAlphabet(alphabet);
    final int[][] mask = new int[alphabet][alphabet];
    for (final int[] delta : deltas) {
      for (int first = 0; first < alphabet; ++first) {
        final int middle = first + delta[0];
        final int last = first + delta[1];
        if (middle >= 0 && middle < alphabet && last >= 0 && last < alphabet) {
          mask[first][middle] |= 1 << last;
        }
      }
    }
    return new int[][][] {
      axes.indexOf('H') >= 0 ? mask : null,
      axes.indexOf('V') >= 0 ? mask : null,
      axes.indexOf('D') >= 0 ? mask : null,
      axes.indexOf('A') >= 0 ? mask : null,
    };
  }

  private static int digit(final String word, final int position, final int alphabet) {
    final int d = word.charAt(position) - '0';
    if (d < 0 || d >= alphabet) {
      throw new IllegalArgumentException("Forbidden digit outside alphabet: " + word);
    }
    return d;
  }

  private static int[][][] literal(final int alphabet, final int length, final String... words) {
    if (alphabet < 1 || alphabet > 10 || (length != 2 && length != 3)) {
      throw new IllegalArgumentException("Expected 1..10 digits and length 2 or 3");
    }
    final int[][][] masks = new int[words.length][][];
    for (int j = 0; j < words.length; ++j) {
      if (!words[j].isEmpty()) {
        masks[j] = new int[alphabet][length == 2 ? 1 : alphabet];
        for (final String word : words[j].split(" ")) {
          if (word.length() != length) {
            throw new IllegalArgumentException("Unexpected forbidden word length: " + word);
          }
          masks[j][digit(word, 0, alphabet)][length == 2 ? 0 : digit(word, 1, alphabet)] |= 1 << digit(word, length - 1, alphabet);
        }
      }
    }
    return masks;
  }

  private static int[][] reverse(final int[][] mask, final int alphabet, final boolean pairs) {
    if (mask == null) {
      return null;
    }
    final int[][] reversed = new int[alphabet][pairs ? 1 : alphabet];
    for (int first = 0; first < alphabet; ++first) {
      for (int middle = 0; middle < mask[first].length; ++middle) {
        for (int tail = mask[first][middle]; tail != 0; tail &= tail - 1) {
          reversed[Integer.numberOfTrailingZeros(tail)][middle] |= 1 << first;
        }
      }
    }
    return reversed;
  }

  private static final class State {
    private final String mRow;
    private final String mMask;

    private State(final String row, final String mask) {
      mRow = row;
      mMask = mask;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mRow.equals(other.mRow) && mMask.equals(other.mMask);
    }

    @Override
    public int hashCode() {
      return 31 * mRow.hashCode() + mMask.hashCode();
    }
  }

  private static final class MaskEncoding {
    private final int mBits;
    private final int[] mEncode;
    private final int[] mDecode;

    private MaskEncoding(final int alphabet, final int symbols) {
      mBits = Integer.bitCount(symbols);
      mEncode = new int[1 << alphabet];
      mDecode = new int[1 << mBits];
      for (int k = 0; k < mDecode.length; ++k) {
        int full = 0;
        int bits = k;
        for (int s = symbols; s != 0; s &= s - 1, bits >>>= 1) {
          if ((bits & 1) != 0) {
            full |= s & -s;
          }
        }
        mDecode[k] = full;
        mEncode[full] = k;
      }
    }

    private static int symbols(final int[][]... rules) {
      int used = 0;
      for (final int[][] rule : rules) {
        if (rule != null) {
          for (final int[] first : rule) {
            for (final int mask : first) {
              used |= mask;
            }
          }
        }
      }
      return used;
    }
  }

  private final class Strip {
    private final int mWidth;
    private final int[][] mH;
    private final int[][] mV;
    private final int[][] mAnti;
    private final String mZero;
    private final int[][] mFirstRole;
    private final ArrayList<Z> mTotals = new ArrayList<>();
    private final Cached mCache;
    private final Packed mPacked;
    private Map<State, Z> mCounts;

    private Strip(final int width, final boolean transpose) {
      mWidth = width;
      mH = transpose ? mVertical : mHorizontal;
      mV = transpose ? mHorizontal : mVertical;
      // Transposition reverses the southwest direction, but not the southeast direction.
      mAnti = transpose ? mReversed : mAntidiagonal;
      mZero = new String(new char[width]);
      final State seed = new State("", mZero);
      int rows = 1;
      for (int k = 0; k < width && rows <= 256; ++k) {
        rows *= mAlphabet;
      }
      if (rows <= 256) {
        mFirstRole = null;
        mCache = new Cached(seed, rows);
        mPacked = null;
      } else {
        mCache = null;
        final int digitBits = Integer.SIZE - Integer.numberOfLeadingZeros(mAlphabet - 1);
        final boolean quotient = mQuotient && !mPairs && mAlphabet <= 4;
        final int symbols = quotient ? MaskEncoding.symbols(mV, mDiagonal, mAnti) : mDigits;
        final MaskEncoding encoding = symbols == mDigits ? null : new MaskEncoding(mAlphabet, symbols);
        final int maskBits = encoding == null ? mAlphabet : encoding.mBits;
        mFirstRole = quotient ? firstRoles() : null;
        final long bits = mPairs ? (long) width * mAlphabet + digitBits : (width + 1L) * (digitBits + maskBits);
        if (bits <= Long.SIZE - 1) {
          mPacked = new Packed(digitBits, maskBits, encoding);
        } else {
          mPacked = null;
          mCounts = Map.of(seed, Z.ONE);
        }
      }
    }

    private boolean sameFirstRole(final int j, final int a, final int b) {
      return (mV == null || Arrays.equals(mV[a], mV[b]))
        && (mDiagonal == null || j + 2 >= mWidth || Arrays.equals(mDiagonal[a], mDiagonal[b]))
        && (mAnti == null || j < 2 || Arrays.equals(mAnti[a], mAnti[b]));
    }

    private int[][] firstRoles() {
      final int[][] roles = new int[mWidth][mAlphabet];
      boolean merged = false;
      for (int j = 0; j < mWidth; ++j) {
        for (int d = 0; d < mAlphabet; ++d) {
          int r = 0;
          while (r < d && !sameFirstRole(j, r, d)) {
            ++r;
          }
          roles[j][d] = r;
          merged |= r != d;
        }
      }
      return merged ? roles : null;
    }

    private String previousRowKey(final char[] row) {
      if (mPairs) {
        return "";
      }
      if (mFirstRole == null) {
        return new String(row);
      }
      final char[] roles = new char[mWidth];
      for (int j = 0; j < mWidth; ++j) {
        roles[j] = (char) mFirstRole[j][row[j]];
      }
      return new String(roles);
    }

    private String nextMask(final String previous, final char[] row) {
      if (!mPairs && previous.isEmpty()) {
        return mZero;
      }
      final char[] mask = new char[mWidth];
      for (int j = 0; j < mWidth; ++j) {
        final int forbidden;
        if (mPairs) {
          forbidden = (mV != null ? mV[row[j]][0] : 0)
            | (mDiagonal != null && j >= 1 ? mDiagonal[row[j - 1]][0] : 0)
            | (mAnti != null && j + 1 < mWidth ? mAnti[row[j + 1]][0] : 0);
        } else {
          forbidden = (mV != null ? mV[previous.charAt(j)][row[j]] : 0)
            | (mDiagonal != null && j >= 2 ? mDiagonal[previous.charAt(j - 2)][row[j - 1]] : 0)
            | (mAnti != null && j + 2 < mWidth ? mAnti[previous.charAt(j + 2)][row[j + 1]] : 0);
        }
        mask[j] = (char) forbidden;
      }
      return new String(mask);
    }

    private void extend(final State previous, final char[] row, final int j, final Consumer<State> next) {
      if (j == mWidth) {
        next.accept(new State(previousRowKey(row), nextMask(previous.mRow, row)));
        return;
      }
      int blocked = previous.mMask.charAt(j);
      if (mH != null) {
        if (mPairs && j >= 1) {
          blocked |= mH[row[j - 1]][0];
        } else if (!mPairs && j >= 2) {
          blocked |= mH[row[j - 2]][row[j - 1]];
        }
      }
      for (int free = mDigits & ~blocked; free != 0; free &= free - 1) {
        row[j] = (char) Integer.numberOfTrailingZeros(free);
        extend(previous, row, j + 1, next);
      }
    }

    private final class Cached {
      private final int mRowCapacity;
      private final Map<State, Integer> mIds = new HashMap<>();
      private final ArrayList<State> mStates = new ArrayList<>();
      private final ArrayList<int[]> mEdges = new ArrayList<>();
      private Z[] mVector = {Z.ONE};

      private Cached(final State seed, final int rowCapacity) {
        mRowCapacity = rowCapacity;
        intern(seed);
      }

      private int intern(final State state) {
        final Integer found = mIds.get(state);
        if (found != null) {
          return found;
        }
        final int id = mStates.size();
        mIds.put(state, id);
        mStates.add(state);
        mEdges.add(null);
        return id;
      }

      private int[] followers(final int from, final char[] row) {
        final int[] cached = mEdges.get(from);
        if (cached != null) {
          return cached;
        }
        final int[] targets = new int[mRowCapacity];
        final int[] length = {0};
        extend(mStates.get(from), row, 0, s -> targets[length[0]++] = intern(s));
        final int[] result = Arrays.copyOf(targets, length[0]);
        mEdges.set(from, result);
        return result;
      }

      private Z advance() {
        Z[] next = new Z[mStates.size()];
        final char[] row = new char[mWidth];
        for (int from = 0; from < mVector.length; ++from) {
          final Z count = mVector[from];
          if (count != null) {
            final int[] accepted = followers(from, row);
            if (next.length < mStates.size()) {
              next = Arrays.copyOf(next, Math.max(next.length * 2, mStates.size()));
            }
            for (final int to : accepted) {
              next[to] = next[to] == null ? count : next[to].add(count);
            }
          }
        }
        mVector = next;
        Z sum = Z.ZERO;
        for (final Z value : next) {
          if (value != null) {
            sum = sum.add(value);
          }
        }
        return sum;
      }
    }

    private final class Packed {
      private final int mDigitBits;
      private final int mDigitMask;
      private final int mPackedMask;
      private final int mStride;
      private final MaskEncoding mMaskEncoding;
      private final long mCellMask;
      private final int mExtraShift;
      private final long mBoardMask;
      private Map<Long, Z> mFrontier = Map.of(0L, Z.ONE);
      private boolean mFirst = true;

      private Packed(final int digitBits, final int maskBits, final MaskEncoding encoding) {
        mDigitBits = digitBits;
        mDigitMask = (1 << digitBits) - 1;
        mPackedMask = (1 << maskBits) - 1;
        mMaskEncoding = encoding;
        mStride = mPairs ? mAlphabet : mDigitBits + maskBits;
        mCellMask = (1L << mStride) - 1;
        mExtraShift = mStride * mWidth;
        mBoardMask = (1L << mExtraShift) - 1;
      }

      private int digit(final long state, final int column) {
        return (int) (state >>> (column * mStride)) & mDigitMask;
      }

      private int encode(final int mask) {
        return mMaskEncoding == null ? mask : mMaskEncoding.mEncode[mask];
      }

      private int decode(final int packed) {
        return mMaskEncoding == null ? packed : mMaskEncoding.mDecode[packed];
      }

      private long firstRole(final long state, final int j) {
        final int actual = digit(state, j);
        return state ^ (long) (actual ^ mFirstRole[j][actual]) << (j * mStride);
      }

      private long compressOldDigits(final long state, final int j) {
        if (mFirstRole == null) {
          return state;
        }
        if (mH == null) {
          return firstRole(state, j);
        }
        // Keep the two newest symbols until their last horizontal comparison.
        final long key = j < 2 ? state : firstRole(state, j - 2);
        if (j + 1 < mWidth) {
          return key;
        }
        return j == 0 ? firstRole(key, j) : firstRole(firstRole(key, j - 1), j);
      }

      private void advanceCell(final Map<Long, Z> next, final long state, final Z count, final int j) {
        final int shift = j * mStride;
        final int old = digit(state, j);
        final int extra = (int) (state >>> mExtraShift);
        int blocked = decode((int) (state >>> (shift + mDigitBits)) & mPackedMask);
        if (mH != null && j >= 2) {
          blocked |= mH[digit(state, j - 2)][digit(state, j - 1)];
        }
        final long untouched = state & mBoardMask & ~(mCellMask << shift);
        final boolean inside = !mFirst && j > 0 && j + 1 < mWidth;
        final int carry = !mFirst && mDiagonal != null && j + 2 < mWidth ? old : 0;
        for (int free = mDigits & ~blocked; free != 0; free &= free - 1) {
          final int x = Integer.numberOfTrailingZeros(free);
          int mask = extra >>> mDigitBits;
          if (!mFirst && mV != null) {
            mask |= encode(mV[old][x]);
          }
          long key = untouched | (long) (x | (mask << mDigitBits)) << shift;
          if (inside && mAnti != null) {
            key |= (long) encode(mAnti[digit(state, j + 1)][x]) << (shift - mStride + mDigitBits);
          }
          final int pending = inside && mDiagonal != null ? encode(mDiagonal[extra & mDigitMask][x]) : 0;
          key |= (long) (carry | (pending << mDigitBits)) << mExtraShift;
          next.merge(compressOldDigits(key, j), count, Z::add);
        }
      }

      private void advancePairCell(final Map<Long, Z> next, final long state, final Z count, final int j) {
        final int shift = j * mStride;
        final int left = (int) (state >>> mExtraShift);
        int blocked = (int) (state >>> shift) & mDigits;
        if (j > 0 && mH != null) {
          blocked |= mH[left][0];
        }
        final long untouched = state & mBoardMask & ~(mCellMask << shift);
        final int diagonal = j > 0 && mDiagonal != null ? mDiagonal[left][0] : 0;
        for (int free = mDigits & ~blocked; free != 0; free &= free - 1) {
          final int x = Integer.numberOfTrailingZeros(free);
          final int mask = diagonal | (mV != null ? mV[x][0] : 0);
          long key = untouched | (long) mask << shift;
          if (j > 0 && mAnti != null) {
            key |= (long) mAnti[x][0] << (shift - mStride);
          }
          if (j + 1 < mWidth && (mH != null || mDiagonal != null)) {
            key |= (long) x << mExtraShift;
          }
          next.merge(key, count, Z::add);
        }
      }

      private Z advance() {
        for (int j = 0; j < mWidth; ++j) {
          final Map<Long, Z> next = new HashMap<>();
          for (final Map.Entry<Long, Z> e : mFrontier.entrySet()) {
            if (mPairs) {
              advancePairCell(next, e.getKey(), e.getValue(), j);
            } else {
              advanceCell(next, e.getKey(), e.getValue(), j);
            }
          }
          mFrontier = next;
        }
        mFirst = false;
        Z sum = Z.ZERO;
        for (final Z value : mFrontier.values()) {
          sum = sum.add(value);
        }
        return sum;
      }
    }

    private Z advanceSparse() {
      final Map<State, Z> next = new HashMap<>();
      final char[] row = new char[mWidth];
      for (final Map.Entry<State, Z> e : mCounts.entrySet()) {
        extend(e.getKey(), row, 0, state -> next.merge(state, e.getValue(), Z::add));
      }
      mCounts = next;
      Z sum = Z.ZERO;
      for (final Z value : next.values()) {
        sum = sum.add(value);
      }
      return sum;
    }

    private Z count(final int height) {
      while (mTotals.size() < height) {
        if (mCache != null) {
          mTotals.add(mCache.advance());
        } else if (mPacked != null) {
          mTotals.add(mPacked.advance());
        } else {
          mTotals.add(advanceSparse());
        }
      }
      return mTotals.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    final boolean transpose = n < k;
    final int width = Math.min(n, k);
    return (transpose ? mTransposed : mForward)
      .computeIfAbsent(width, w -> new Strip(w, transpose)).count(Math.max(n, k));
  }
}
