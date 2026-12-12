package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Equal-frequency strips with directed modular restrictions between neighboring cells.
 * @author Gregory Morse
 */
public final class BalancedDirectionalStrips {

  /** Position of a constrained neighbor. */
  public enum Direction {
    /** One row above. */
    NORTH(-1, 0),
    /** One row below. */
    SOUTH(1, 0),
    /** One column to the right. */
    EAST(0, 1),
    /** One column to the left. */
    WEST(0, -1),
    /** One row above and column to the left. */
    NORTHWEST(-1, -1),
    /** One row above and column to the right. */
    NORTHEAST(-1, 1),
    /** One row below and column to the left. */
    SOUTHWEST(1, -1),
    /** One row below and column to the right. */
    SOUTHEAST(1, 1);

    private final int mDr;
    private final int mDc;

    Direction(final int dr, final int dc) {
      mDr = dr;
      mDc = dc;
    }
  }

  /** Required difference of a cell's label minus its neighbor's, modulo the alphabet size. */
  public enum Rule {
    /** Difference zero or one. */
    SAME_OR_NEXT,
    /** All differences other than one. */
    NOT_NEXT
  }

  private static final class Step {
    private final int mColumn;
    private final int mShift;

    private Step(final int column, final int shift) {
      mColumn = column;
      mShift = shift;
    }
  }

  private static final class DenseColumn {
    private final Z[] mValues;
    private int[] mIndices = new int[16];
    private int mSize;

    private DenseColumn(final int volume) {
      mValues = new Z[volume];
    }

    private void add(final int index, final Z value) {
      final Z old = mValues[index];
      if (old == null) {
        if (mSize == mIndices.length) {
          mIndices = Arrays.copyOf(mIndices, Math.min(mValues.length, mSize * 2));
        }
        mIndices[mSize++] = index;
        mValues[index] = value;
      } else {
        mValues[index] = old.add(value);
      }
    }

    private void clear() {
      for (int i = 0; i < mSize; ++i) {
        mValues[mIndices[i]] = null;
      }
      mSize = 0;
    }
  }

  // Use one transfer for both halves, with primitive packed histogram keys.
  private final class PackedQuota {
    private final int mN;
    private final int mBits;
    private final int mBitsAll;
    private final long mDigits;
    private final long mDigit;
    private final long mUnit;
    private final long mGuard;
    private final long mLimit;
    private final long[] mMasks;
    private final long[] mProfiles = new long[mTransitions.size()];
    private final int[] mFolds = new int[mProfiles.length];
    private final int[] mBottoms = new int[mProfiles.length];
    private final PackedStripLayer mScratchA = new PackedStripLayer();
    private final PackedStripLayer mScratchB = new PackedStripLayer();

    private PackedQuota(final int n, final int bits) {
      mN = n;
      mBits = bits;
      mBitsAll = bits * mK;
      mDigits = (1L << mBitsAll) - 1;
      mDigit = (1L << bits) - 1;
      mUnit = mDigits / mDigit;
      mGuard = mUnit << (bits - 1);
      mLimit = mGuard + mUnit * n;
      mMasks = new long[mK];
      for (int j = 1; j < mK; ++j) {
        mMasks[j] = (1L << (j * bits)) - 1;
      }
    }

    private long profile(final int column) {
      if (mProfiles[column] == 0) {
        final int[] counts = histogram(column);
        long packed = 0;
        for (int i = mK - 1; i >= 0; --i) {
          packed = (packed << mBits) | counts[i];
        }
        mProfiles[column] = packed;
      }
      return mProfiles[column];
    }

    private long key(final int column, final long packed) {
      return ((long) column << mBitsAll) | packed;
    }

    private boolean fits(final long packed) {
      return ((mLimit - packed) & mGuard) == mGuard;
    }

    private void advance(final PackedStripLayer from, final PackedStripLayer to, final boolean canContinue) {
      if (mSweep != null && (!mSweep.usesLag() || mK == 5 && mRule == Rule.NOT_NEXT)) {
        mSweep.advance(from, to, mScratchA, mScratchB, mBits, mLimit, mGuard,
          canContinue ? BalancedDirectionalStrips.this::hasSuccessor : null);
        return;
      }
      to.clear();
      for (int i = 0; i < from.capacity(); ++i) {
        final long e = from.key(i);
        if (e != 0) {
          final long packed = e & mDigits;
          final int column = (int) (e >>> mBitsAll);
          int shift = -1;
          long rotated = 0;
          for (final Step move : successors(column)) {
            if (move.mShift != shift) {
              shift = move.mShift;
              rotated = (packed >>> (shift * mBits)) | ((packed & mMasks[shift]) << ((mK - shift) * mBits));
            }
            final long total = rotated + profile(move.mColumn);
            if (fits(total) && (!canContinue || hasSuccessor(move.mColumn))) {
              to.add(key(move.mColumn, total), from.value(i));
            }
          }
        }
      }
    }

    private Z join(final PackedStripLayer left, final PackedStripLayer right) {
      Z total = Z.ZERO;
      for (int i = 0; i < left.capacity(); ++i) {
        final long e = left.key(i);
        if (e != 0) {
          final long used = e & mDigits;
          final int column = (int) (e >>> mBitsAll);
          if (mFolds[column] == 0) {
            final int[] labels = decode(column);
            mFolds[column] = 1 + foldedColumn(labels);
            mBottoms[column] = labels[mK - 1];
          }
          long reflected = 0;
          int p = mBottoms[column];
          for (int j = 0; j < mK; ++j) {
            reflected |= ((used >>> (p * mBits)) & mDigit) << (j * mBits);
            p = p == 0 ? mK - 1 : p - 1;
          }
          final int folded = mFolds[column] - 1;
          final long other = mUnit * mN + profile(folded) - reflected;
          final Z count = right.get(key(folded, other));
          if (count != null) {
            total = total.add(left.value(i).multiply(count));
          }
        }
      }
      return total;
    }

    private Z count() {
      final int half = (mN + 2) / 2;
      PackedStripLayer current = new PackedStripLayer();
      PackedStripLayer next = new PackedStripLayer();
      for (final Step first : mFirst) {
        final long packed = profile(first.mColumn);
        if (fits(packed) && (mN == 1 || hasSuccessor(first.mColumn))) {
          current.add(key(first.mColumn, packed), Z.ONE);
        }
      }
      for (int j = 1; j < half; ++j) {
        advance(current, next, j + 1 < half || mN > 2);
        final PackedStripLayer old = current;
        current = next;
        next = old;
      }
      return join((mN & 1) == 0 ? next : current, current);
    }
  }

  // The number of placed cells supplies the fourth count. Index the other three
  // and maintain the set of occupied entries, not all the entries of the cube.
  private final class QuaternaryQuota {
    private final int mCapacity;
    private final int mSide;
    private final int mSquare;
    private final int mVolume;
    private final int mBits;
    private final long mGuard;
    private final long mLimit;
    private final long[] mLowMask = new long[4];
    private final DenseColumn[] mFirstLayer = new DenseColumn[64];
    private final DenseColumn[] mSecondLayer = new DenseColumn[64];
    private final long[] mProfiles = new long[64];
    private final int[] mIncrements = new int[64];
    private final int[] mFolded = new int[64];
    private final int[] mBottom = new int[64];
    private int mColumns;

    private QuaternaryQuota(final int capacity) {
      mCapacity = capacity;
      mSide = capacity + 1;
      mSquare = mSide * mSide;
      mVolume = mSquare * mSide;
      mBits = Integer.SIZE + 1 - Integer.numberOfLeadingZeros(Math.max(capacity, 4));
      final long unit = (1L << (3 * mBits)) | (1L << (2 * mBits)) | (1L << mBits) | 1;
      mGuard = unit << (mBits - 1);
      mLimit = mGuard + unit * capacity;
      for (int s = 1; s < 4; ++s) {
        mLowMask[s] = (1L << (s * mBits)) - 1;
      }
      for (int c = 0; c < mProfiles.length; ++c) {
        final int[] h = histogram(c);
        mProfiles[c] = (long) h[0] | ((long) h[1] << mBits) | ((long) h[2] << (2 * mBits)) | ((long) h[3] << (3 * mBits));
        mIncrements[c] = h[0] + h[1] * mSide + h[2] * mSquare;
        final int[] labels = decode(c);
        mBottom[c] = labels[3];
        mFolded[c] = foldedColumn(labels);
      }
    }

    private void add(final DenseColumn[] layer, final int column, final int index, final Z count) {
      if (layer[column] == null) {
        layer[column] = new DenseColumn(mVolume);
      }
      layer[column].add(index, count);
    }

    private void advance() {
      final DenseColumn[] from = (mColumns & 1) == 0 ? mSecondLayer : mFirstLayer;
      final DenseColumn[] to = (mColumns & 1) == 0 ? mFirstLayer : mSecondLayer;
      for (final DenseColumn column : to) {
        if (column != null) {
          column.clear();
        }
      }
      if (mColumns == 0) {
        for (final Step first : mFirst) {
          final int column = first.mColumn;
          if (((mLimit - mProfiles[column]) & mGuard) == mGuard) {
            add(to, column, mIncrements[column], Z.ONE);
          }
        }
      } else {
        final int placed = 4 * mColumns;
        final int[] shiftedIndex = new int[4];
        for (int column = 0; column < from.length; ++column) {
          final DenseColumn source = from[column];
          if (source != null && source.mSize != 0) {
            final List<Step> moves = successors(column);
            for (int i = 0; i < source.mSize; ++i) {
              final int index = source.mIndices[i];
              final int a = index % mSide;
              final int b = (index / mSide) % mSide;
              final int c = index / mSquare;
              final int d = placed - a - b - c;
              final long packed = a | ((long) b << mBits) | ((long) c << (2 * mBits)) | ((long) d << (3 * mBits));
              shiftedIndex[0] = index;
              shiftedIndex[1] = b + c * mSide + d * mSquare;
              shiftedIndex[2] = c + d * mSide + a * mSquare;
              shiftedIndex[3] = d + a * mSide + b * mSquare;
              int shift = -1;
              long rotated = 0;
              for (final Step move : moves) {
                if (move.mShift != shift) {
                  shift = move.mShift;
                  rotated = (packed >>> (shift * mBits)) | ((packed & mLowMask[shift]) << ((4 - shift) * mBits));
                }
                if (((mLimit - rotated - mProfiles[move.mColumn]) & mGuard) == mGuard) {
                  add(to, move.mColumn, shiftedIndex[shift] + mIncrements[move.mColumn], source.mValues[index]);
                }
              }
            }
          }
        }
      }
      ++mColumns;
    }

    private Z join(final int n) {
      final int half = (n + 1) / 2;
      final int degree = 4 * half;
      final DenseColumn[] left = (half & 1) == 0 ? mSecondLayer : mFirstLayer;
      final DenseColumn[] right = (mColumns & 1) == 0 ? mSecondLayer : mFirstLayer;
      final int uniform = n * (1 + mSide + mSquare);
      final int[] counts = new int[4];
      Z result = Z.ZERO;
      for (int p = 0; p < left.length; ++p) {
        final DenseColumn a = left[p];
        final int folded = mFolded[p];
        final DenseColumn b = right[folded];
        if (a != null && b != null && b.mSize != 0) {
          final int shift = mBottom[p];
          final int target = uniform + mIncrements[folded];
          for (int j = 0; j < a.mSize; ++j) {
            final int i = a.mIndices[j];
            counts[0] = i % mSide;
            counts[1] = (i / mSide) % mSide;
            counts[2] = i / mSquare;
            counts[3] = degree - counts[0] - counts[1] - counts[2];
            if (counts[0] <= n && counts[1] <= n && counts[2] <= n && counts[3] <= n) {
              // The central column belongs to both halves. Reflect rows and
              // negate labels in the right half to use the same transfer.
              final int used = counts[shift] + counts[(shift + 3) & 3] * mSide + counts[(shift + 2) & 3] * mSquare;
              final Z other = b.mValues[target - used];
              if (other != null) {
                result = result.add(a.mValues[i].multiply(other));
              }
            }
          }
        }
      }
      return result;
    }
  }

  private final int mK;
  private final int mAll;
  private final Rule mRule;
  private final EnumSet<Direction> mDirections;
  private final int[] mForward;
  private final int[] mReverse;
  private final int[] mVertical;
  private final List<List<Step>> mTransitions;
  private final int[][] mHistograms;
  private final byte[] mCanAdvance;
  private final List<Step> mFirst;
  private final BalancedRowSweep mSweep;
  private final List<Z> mCounts = new ArrayList<>();
  private final Map<Integer, Z> mPathResults = new HashMap<>();
  private BalancedPathQuotas mPaths;
  private Z[][] mTernary;
  private QuaternaryQuota mQuaternary;
  private int mN = 0;

  /**
   * Prepare a strip counter, with as many labels as rows.
   * @param k number of rows and labels
   * @param rule modular rule
   * @param first first direction
   * @param other additional directions
   */
  public BalancedDirectionalStrips(final int k, final Rule rule, final Direction first, final Direction... other) {
    this(k, rule, false, first, other);
  }

  /**
   * Choose the cell-wise transfer for strips with expensive full-column transitions.
   * @param k strip height and alphabet size
   * @param rule modular rule
   * @param first a constrained neighbor
   * @param other any further constrained neighbors
   * @return the cell-wise strip counter
   */
  public static BalancedDirectionalStrips cellwise(final int k, final Rule rule, final Direction first, final Direction... other) {
    return new BalancedDirectionalStrips(k, rule, true, first, other);
  }

  private BalancedDirectionalStrips(final int k, final Rule rule, final boolean cellwise, final Direction first, final Direction... other) {
    mK = k;
    mRule = rule;
    mAll = (1 << k) - 1;
    mDirections = EnumSet.of(first, other);
    if (cellwise && k >= 5 && (mDirections.contains(Direction.NORTHWEST) || mDirections.contains(Direction.SOUTHEAST))
        && !mDirections.contains(Direction.SOUTHWEST) && !mDirections.contains(Direction.NORTHEAST)) {
      // Row reflection moves predecessor dependencies below the sweep. Restore
      // the fixed corner by the unique global label shift.
      final EnumSet<Direction> directions = mDirections.clone();
      mDirections.clear();
      for (final Direction d : directions) {
        for (final Direction reflected : Direction.values()) {
          if (reflected.mDc == d.mDc && reflected.mDr == -d.mDr) {
            mDirections.add(reflected);
          }
        }
      }
    }
    mForward = new int[k];
    mReverse = new int[k];
    mVertical = new int[k];
    for (int a = 0; a < k; ++a) {
      final int increment = 1 << ((a + 1) % k);
      final int decrement = 1 << ((a + k - 1) % k);
      mForward[a] = rule == Rule.SAME_OR_NEXT ? (1 << a) | increment : mAll ^ increment;
      mReverse[a] = rule == Rule.SAME_OR_NEXT ? (1 << a) | decrement : mAll ^ decrement;
      mVertical[a] = (mDirections.contains(Direction.NORTH) ? mForward[a] : mAll)
        & (mDirections.contains(Direction.SOUTH) ? mReverse[a] : mAll);
    }
    int types = 1;
    for (int i = 1; i < k; ++i) {
      types = Math.multiplyExact(types, k);
    }
    mTransitions = new ArrayList<>(Collections.nCopies(types, null));
    mHistograms = new int[types][];
    mCanAdvance = new byte[types];
    mFirst = successors(null);
    mSweep = cellwise && k >= 5 ? new BalancedRowSweep(k, types, mVertical, crosses()) : null;
    mCounts.add(Z.ONE);
  }

  private int[][] crosses() {
    final int[][] masks = new int[3][mK];
    for (final int[] mask : masks) {
      Arrays.fill(mask, mAll);
    }
    for (final Direction d : mDirections) {
      if (d.mDc != 0) {
        final int[] mask = masks[1 - d.mDc * d.mDr];
        for (int r = 0; r < mK; ++r) {
          mask[r] &= d.mDc < 0 ? mForward[r] : mReverse[r];
        }
      }
    }
    return masks;
  }

  private void append(final List<Step> output, final int[] masks, final int[] column, final int row) {
    if (row == mK) {
      final int shift = column[0];
      int code = 0;
      for (int i = mK - 1; i > 0; --i) {
        code = code * mK + (column[i] + mK - shift) % mK;
      }
      output.add(new Step(code, shift));
    } else {
      int choices = masks[row];
      if (row > 0) {
        choices &= mVertical[column[row - 1]];
      }
      while (choices != 0) {
        column[row] = Integer.numberOfTrailingZeros(choices);
        choices &= choices - 1;
        append(output, masks, column, row + 1);
      }
    }
  }

  private int[] decode(int code) {
    final int[] column = new int[mK];
    for (int row = 1; row < mK; ++row) {
      column[row] = code % mK;
      code /= mK;
    }
    return column;
  }

  private int foldedColumn(final int[] labels) {
    int folded = 0;
    for (int r = mK - 1; r > 0; --r) {
      folded = folded * mK + (labels[mK - 1] + mK - labels[mK - 1 - r]) % mK;
    }
    return folded;
  }

  private int neighborMask(final int[] before, final int row) {
    int mask = mAll;
    for (final Direction d : mDirections) {
      final int target = row - d.mDc * d.mDr;
      if (target >= 0 && target < mK) {
        if (d.mDc < 0) {
          mask &= mForward[before[target]];
        } else if (d.mDc > 0) {
          mask &= mReverse[before[target]];
        }
      }
    }
    return mask;
  }

  private boolean hasSuccessor(final int code) {
    if (mCanAdvance[code] == 0) {
      final int[] before = decode(code);
      int possible = neighborMask(before, 0);
      for (int row = 1; row < mK && possible != 0; ++row) {
        int next = 0;
        while (possible != 0) {
          next |= mVertical[Integer.numberOfTrailingZeros(possible)];
          possible &= possible - 1;
        }
        possible = next & neighborMask(before, row);
      }
      mCanAdvance[code] = possible != 0 ? (byte) 1 : (byte) -1;
    }
    return mCanAdvance[code] > 0;
  }

  private List<Step> successors(final int[] before) {
    final int[] masks = new int[mK];
    for (int row = 0; row < mK; ++row) {
      masks[row] = before == null ? (row == 0 ? 1 : mAll) : neighborMask(before, row);
      if (masks[row] == 0) {
        return Collections.emptyList();
      }
    }
    final List<Step> output = new ArrayList<>();
    append(output, masks, new int[mK], 0);
    return output;
  }

  private List<Step> successors(final int code) {
    if (mTransitions.get(code) == null) {
      mTransitions.set(code, successors(decode(code)));
    }
    return mTransitions.get(code);
  }

  private int[] histogram(final int code) {
    if (mHistograms[code] == null) {
      final int[] counts = new int[mK];
      for (final int value : decode(code)) {
        ++counts[value];
      }
      mHistograms[code] = counts;
    }
    return mHistograms[code];
  }

  private Z packed(final int code, final int bits, final Z[] cache) {
    if (cache[code] == null) {
      Z hist = Z.ZERO;
      for (int i = mK - 1; i >= 0; --i) {
        hist = hist.shiftLeft(bits).add(histogram(code)[i]);
      }
      cache[code] = hist;
    }
    return cache[code];
  }

  private static void add(final Map<Integer, Map<Z, Z>> states, final int column, final Z pending, final Z value) {
    states.computeIfAbsent(column, key -> new HashMap<>()).merge(pending, value, Z::add);
  }

  private Z quota(final int n) {
    final int bits = Integer.SIZE + 1 - Integer.numberOfLeadingZeros(Math.max(n, mK));
    final Z[] masks = new Z[mK];
    for (int i = 0; i < mK; ++i) {
      masks[i] = Z.ONE.shiftLeft((long) i * bits).subtract(1);
    }
    final Z unit = Z.ONE.shiftLeft((long) mK * bits).subtract(1).divide(masks[1]);
    final Z guard = unit.shiftLeft(bits - 1);
    final Z initial = guard.add(unit.multiply(n));
    final Z[] profiles = new Z[mTransitions.size()];
    Map<Integer, Map<Z, Z>> states = new HashMap<>();
    for (final Step first : mFirst) {
      final Z remain = initial.subtract(packed(first.mColumn, bits, profiles));
      if (remain.and(guard).equals(guard)) {
        add(states, first.mColumn, remain, Z.ONE);
      }
    }
    for (int col = 1; col < n; ++col) {
      final Map<Integer, Map<Z, Z>> next = new HashMap<>();
      for (final Map.Entry<Integer, Map<Z, Z>> start : states.entrySet()) {
        final List<Step> moves = successors(start.getKey());
        for (final Map.Entry<Z, Z> term : start.getValue().entrySet()) {
          int shift = -1;
          Z rotated = Z.ZERO;
          for (final Step move : moves) {
            if (move.mShift != shift) {
              shift = move.mShift;
              final Z e = term.getKey();
              // Relabel the new top cell zero; rotate the remaining quotas along with the labels.
              rotated = e.shiftRight((long) shift * bits).add(e.and(masks[shift]).shiftLeft((long) (mK - shift) * bits));
            }
            final Z rest = rotated.subtract(packed(move.mColumn, bits, profiles));
            if (rest.and(guard).equals(guard)) {
              add(next, move.mColumn, rest, term.getValue());
            }
          }
        }
      }
      states = next;
    }
    Z result = Z.ZERO;
    for (final Map<Z, Z> state : states.values()) {
      result = result.add(state.getOrDefault(guard, Z.ZERO));
    }
    return result;
  }

  private static void addDense(final Z[][] dest, final int column, final int side, final int a, final int b, final Z count) {
    if (dest[column] == null) {
      dest[column] = new Z[side * side];
    }
    final Z[] row = dest[column];
    final int index = a * side + b;
    row[index] = row[index] == null ? count : row[index].add(count);
  }

  private void extendTernary() {
    final int side = 3 * (mN + 1) + 1;
    final Z[][] next = new Z[mTransitions.size()][];
    if (mN == 0) {
      for (final Step first : mFirst) {
        final int[] hist = histogram(first.mColumn);
        addDense(next, first.mColumn, side, hist[0], hist[1], Z.ONE);
      }
    } else {
      final int oldSize = side - 3;
      for (int p = 0; p < mTernary.length; ++p) {
        if (mTernary[p] != null) {
          final List<Step> moves = successors(p);
          final Z[] from = mTernary[p];
          for (int a = 0; a < oldSize; ++a) {
            for (int b = 0; a + b < oldSize; ++b) {
              final Z count = from[a * oldSize + b];
              if (count != null) {
                final int c = oldSize - 1 - a - b;
                for (final Step move : moves) {
                  final int[] hist = histogram(move.mColumn);
                  final int shift = move.mShift;
                  final int u = shift == 0 ? a : shift == 1 ? b : c;
                  final int v = shift == 0 ? b : shift == 1 ? c : a;
                  addDense(next, move.mColumn, side, u + hist[0], v + hist[1], count);
                }
              }
            }
          }
        }
      }
    }
    mTernary = next;
    ++mN;
    Z total = Z.ZERO;
    for (final Z[] row : next) {
      if (row != null && row[mN * (side + 1)] != null) {
        total = total.add(row[mN * (side + 1)]);
      }
    }
    mCounts.add(total);
  }

  /**
   * Count strips with n columns, n occurrences of each label, and upper-left label zero.
   * @param n number of columns
   * @return count
   */
  public Z count(final long n) {
    final int length = Math.toIntExact(n);
    if (length == 0) {
      return Z.ONE;
    }
    if (mK == 3) {
      while (mN < length) {
        extendTernary();
      }
      return mCounts.get(length);
    }
    if (mDirections.size() == 1) {
      final Direction direction = mDirections.iterator().next();
      final boolean diagonal = direction.mDc != 0 && direction.mDr != 0;
      final int span = diagonal ? Math.min(mK, length) : direction.mDc == 0 ? mK : length;
      final int copies = diagonal ? Math.abs(mK - length) + 1 : direction.mDc == 0 ? length : mK;
      final long capacity = Long.highestOneBit(2L * Math.max(length, mK) - 1);
      // The guard lane must also have room for a sum of two capped counts.
      final int bits = Long.SIZE + 2 - Long.numberOfLeadingZeros(capacity);
      if (mK * bits < Long.SIZE - 1) {
        if (!mPathResults.containsKey(length)) {
          if (mPaths == null || !mPaths.canUse(length, span, copies)) {
            mPaths = new BalancedPathQuotas(mForward, (int) capacity, span, bits, diagonal);
          }
          mPathResults.put(length, mPaths.count(length, copies));
        }
        return mPathResults.get(length);
      }
    }
    // At most eight million addressable slots per frontier; the sparse
    // general transfer remains available beyond the dense crossover.
    final int maxCapacity = 49;
    if (mK == 4 && length <= maxCapacity) {
      if (length < mCounts.size()) {
        return mCounts.get(length);
      }
      if (mQuaternary == null || mQuaternary.mCapacity < length) {
        final int capacity = Math.min(maxCapacity, Math.max(4, Integer.highestOneBit(2 * length - 1)));
        mQuaternary = new QuaternaryQuota(capacity);
      }
      while (mCounts.size() <= length) {
        final int next = mCounts.size();
        while (mQuaternary.mColumns < (next + 2) / 2) {
          mQuaternary.advance();
        }
        mCounts.add(mQuaternary.join(next));
      }
      return mCounts.get(length);
    }
    final int bits = Integer.SIZE + 1 - Integer.numberOfLeadingZeros(Math.max(length, mK));
    final long types = mSweep != null && mSweep.usesLag() ? (long) mTransitions.size() * mK : mTransitions.size();
    if (mK >= 5 && mK * bits + Long.SIZE - Long.numberOfLeadingZeros(types - 1) < Long.SIZE) {
      return new PackedQuota(length, bits).count();
    }
    return quota(length);
  }

  Z countWithQuotas(final int n) {
    return quota(n);
  }
}
