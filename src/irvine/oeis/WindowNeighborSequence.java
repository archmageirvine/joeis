package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts square arrays with prescribed near-full window sums and no isolated value.
 * @author Gregory Morse
 */
public class WindowNeighborSequence extends AbstractSequence {
  private static final PackedProfileCounts UNAVAILABLE = new PackedProfileCounts();
  private final int mThickness;
  private final int mSum;
  private final int[] mSquare;
  private final int mBits;
  private final int mMask;
  private final int mCostBits;
  private final int mCostMask;
  private int mN;

  /**
   * Define the window size and sum.
   * @param thickness difference between the board side and the window side
   * @param sum each window's sum
   */
  public WindowNeighborSequence(final int thickness, final int sum) {
    super(thickness + 2);
    mThickness = thickness;
    mN = thickness + 1;
    mSum = sum;
    // Every equal adjacent pair is included in some window of side at least two.
    mSquare = new int[1 + Functions.SQRT.i(sum / 2)];
    for (int k = 1; k < mSquare.length; ++k) {
      mSquare[k] = k * k;
    }
    mBits = Integer.SIZE - Integer.numberOfLeadingZeros(2 * mSquare.length - 1);
    mMask = (1 << mBits) - 1;
    mCostBits = Integer.SIZE - Integer.numberOfLeadingZeros(sum);
    mCostMask = (1 << mCostBits) - 1;
  }

  private final class Halves {
    private final int mSide;
    private final int mColumns = mThickness + 1;
    private final int mGroupBits = mColumns * mCostBits;
    private final long mGroupMask = (1L << mGroupBits) - 1;
    private final int mWideBits = Integer.SIZE - Integer.numberOfLeadingZeros(3 * mSum) + 1;
    private final long mHigh;
    private final long mBias;
    private final long mFlags;
    private final long[] mCodes;
    private final long[] mWideCodes;
    private final int mShort;

    private Halves(final int side) {
      mSide = side;
      mShort = (side + 1) / 2;
      mCodes = new long[side];
      mWideCodes = new long[side];
      long ones = 0;
      long flags = 0;
      for (int c = 0; c < side; ++c) {
        flags |= 1L << (c * mBits);
        for (int j = 0; j < mColumns; ++j) {
          if (j <= c && c < j + side - mThickness) {
            mCodes[c] |= 1L << (j * mCostBits);
            mWideCodes[c] |= 1L << (j * mWideBits);
          }
          ones |= 1L << (j * mWideBits);
        }
      }
      final long guard = 1L << (mWideBits - 1);
      mHigh = guard * ones;
      mBias = (guard - mSum - 1) * ones;
      mFlags = flags;
    }

    private long totals(final long charge) {
      long result = 0;
      for (int r = 0; r < mColumns; ++r) {
        result += (charge >>> (r * mGroupBits)) & mGroupMask;
      }
      return result;
    }

    private long wide(final long total) {
      long result = 0;
      for (int j = 0; j < mColumns; ++j) {
        result |= ((total >>> (j * mCostBits)) & mCostMask) << (j * mWideBits);
      }
      return result;
    }

    private final class Cell {
      private final int mCol;
      private final int mRow;
      private final int mShift;
      private final int mLeftShift;
      private final boolean mPaidCurrently;
      private final boolean mPaidPreviously;
      private final boolean mRightEdge;
      private final int mHere;
      private final int mBelow;
      private final Map<Long, PackedProfileCounts> mNext = new HashMap<>();
      private final int mQ = mSquare.length;

      private Cell(final int row, final int col) {
        mCol = col;
        mRow = row;
        mShift = col * mBits;
        mLeftShift = mShift - mBits;
        mPaidCurrently = row + 1 < mShort;
        mPaidPreviously = row < mShort;
        mRightEdge = col + 1 == mSide;
        mHere = mGroupBits * Math.min(row, mThickness);
        mBelow = mGroupBits * Math.min(row + 1, mThickness);
      }

      private PackedProfileCounts target(final long charge, final long bound, final int x, final int left, final int last) {
        final long here = mSquare[x] * mWideCodes[mCol];
        final long below = (left == 0 ? 0 : mSquare[left] * mWideCodes[mCol - 1]) + mSquare[last] * mWideCodes[mCol];
        if (((bound + here + below + mBias) & mHigh) != 0) {
          return UNAVAILABLE;
        }
        final long used = (mSquare[x] * mCodes[mCol]) << mHere;
        final long due = ((left == 0 ? 0 : mSquare[left] * mCodes[mCol - 1]) + mSquare[last] * mCodes[mCol]) << mBelow;
        return mNext.computeIfAbsent(charge + used + due, q -> new PackedProfileCounts());
      }

      private void accept(final long charge, final PackedProfileCounts prior) {
        final long bound = wide(totals(charge));
        final PackedProfileCounts[] destinations = new PackedProfileCounts[mQ * mQ * mQ];
        final long clear = ~((long) mMask << mShift);
        for (int slot = 0; slot < prior.capacity(); ++slot) {
          final long weight = prior.count(slot);
          if (weight != 0) {
            final long word = prior.key(slot);
            final int above = (int) (word >>> mShift) & mMask;
            final int left = mCol == 0 ? 0 : (int) (word >>> mLeftShift) & mMask;
            final int upper = above >>> 1;
            final boolean forced = mRow > 0 && (above & 1) != 0;
            final int first = forced ? upper : 0;
            final int last = forced ? upper : mQ - 1;
            for (int x = first; x <= last; ++x) {
              final boolean sameLeft = mCol > 0 && x == left >>> 1;
              final boolean need = !sameLeft && !(mRow > 0 && x == upper);
              final int used = forced && mPaidPreviously ? 0 : x;
              final int due = mPaidCurrently && (left & 1) != 0 && !sameLeft ? left >>> 1 : 0;
              final int end = mPaidCurrently && mRightEdge && need ? x : 0;
              final int j = (used * mQ + due) * mQ + end;
              PackedProfileCounts dst = destinations[j];
              if (dst == null) {
                dst = target(charge, bound, used, due, end);
                destinations[j] = dst;
              }
              if (dst != UNAVAILABLE) {
                long out = (word & clear) | ((long) (2 * x + (need ? 1 : 0)) << mShift);
                if (sameLeft) {
                  out &= ~(1L << mLeftShift);
                }
                dst.add(out, weight, weight < 0 ? prior.large(word) : null);
              }
            }
          }
        }
      }
    }

    private int color(final long word, final int shift) {
      return (int) (word >>> (shift + 1)) & (mMask >>> 1);
    }

    private long opposite(long endpoint) {
      long result = 0;
      for (int r = 0; r < mThickness; ++r) {
        result = (result << mGroupBits) | (endpoint & mGroupMask);
        endpoint >>>= mGroupBits;
      }
      return result;
    }

    private long reflected(final long endpoint) {
      long result = 0;
      for (int r = 0; r < mThickness; ++r) {
        long row = endpoint >>> (r * mGroupBits);
        long reverse = 0;
        for (int c = 0; c < mColumns; ++c) {
          reverse = (reverse << mCostBits) | (row & mCostMask);
          row >>>= mCostBits;
        }
        result |= reverse << (r * mGroupBits);
      }
      return result;
    }

    private Z glue(final Map<Long, PackedProfileCounts> upper, final Map<Long, PackedProfileCounts> lower) {
      Z total = Z.ZERO;
      for (final Map.Entry<Long, PackedProfileCounts> e : upper.entrySet()) {
        final long charge = e.getKey();
        final long endpoint = charge & ((1L << (mThickness * mGroupBits)) - 1);
        final long opposite = opposite(endpoint);
        final long used = totals(charge);
        final long endpointSum = totals(endpoint);
        final PackedProfileCounts words = e.getValue();
        for (int k = 0; k < words.capacity(); ++k) {
          final long count = words.count(k);
          if (count != 0) {
            final long word = words.key(k);
            long shared = 0;
            long allowed = 0;
            for (int c = 0, shift = 0; c < mSide; ++c, shift += mBits) {
              final int x = color(word, shift);
              shared += mSquare[x] * mCodes[c];
              if ((word & (1L << shift)) == 0 && !(c > 0 && color(word, shift - mBits) == x)
                && !(c + 1 < mSide && color(word, shift + mBits) == x)) {
                allowed |= 1L << shift;
              }
            }
            long complement = 0;
            boolean possible = true;
            for (int j = 0, shift = 0; j < mColumns; ++j, shift += mCostBits) {
              final int v = mSum + ((int) (shared >>> shift) & mCostMask) - ((int) (used >>> shift) & mCostMask);
              if (v < 0 || v + ((int) (endpointSum >>> shift) & mCostMask) > mSum) {
                possible = false;
                break;
              }
              complement |= (long) v << shift;
            }
            if (possible) {
              final PackedProfileCounts other = lower.get(opposite | (complement << (mThickness * mGroupBits)));
              if (other != null) {
                Z subtotal = Z.ZERO;
                final long colors = word & ~mFlags;
                long flags = allowed;
                while (true) {
                  subtotal = subtotal.add(other.get(colors | flags));
                  if (flags == 0) {
                    break;
                  }
                  flags = (flags - 1) & allowed;
                }
                if (!subtotal.isZero()) {
                  total = total.add(subtotal.multiply(count < 0 ? words.large(word) : Z.valueOf(count)));
                }
              }
            }
          }
        }
      }
      return total;
    }

    private Map<Long, PackedProfileCounts> rows(Map<Long, PackedProfileCounts> layer, final int start, final int end) {
      for (int r = start; r < end; ++r) {
        for (int c = 0; c < mSide; ++c) {
          final Cell cell = new Cell(r, c);
          layer.forEach(cell::accept);
          layer = cell.mNext;
        }
      }
      return layer;
    }

    private Z count() {
      final PackedProfileCounts empty = new PackedProfileCounts();
      empty.add(0, 1, null);
      final Map<Long, PackedProfileCounts> exterior = rows(Map.of(0L, empty), 0, mThickness);
      final long eMask = (1L << (mThickness * mGroupBits)) - 1;
      final Map<Long, Map<Long, PackedProfileCounts>> bands = new HashMap<>();
      exterior.forEach((charge, words) -> bands.computeIfAbsent(charge & eMask, v -> new HashMap<>()).put(charge, words));
      exterior.clear();
      final long[] labels = bands.keySet().stream().mapToLong(Long::longValue).toArray();
      final int tall = mSide / 2 + 1;
      Z total = Z.ZERO;
      for (final long label : labels) {
        final long reverse = opposite(label);
        final long reflected = reflected(label);
        final long both = opposite(reflected);
        if (label <= reverse && label <= reflected && label <= both) {
          final Map<Long, PackedProfileCounts> a = bands.remove(label);
          final Map<Long, PackedProfileCounts> b = reverse == label ? a : bands.remove(reverse);
          bands.remove(reflected);
          bands.remove(both);
          if (b != null) {
            // Reflection in either axis preserves the count. Only the band
            // and its vertical opposite interact in the actual join.
            final Map<Long, PackedProfileCounts> upper = rows(a, mThickness, mShort);
            final Map<Long, PackedProfileCounts> lower = label == reverse
              ? rows(upper, mShort, tall) : rows(b, mThickness, tall);
            final Z subtotal = glue(upper, lower);
            final int orbit = 1 + (reverse != label ? 1 : 0)
              + (reflected != label && reflected != reverse ? 1 : 0)
              + (both != label && both != reverse && both != reflected ? 1 : 0);
            total = total.add(subtotal.multiply(orbit));
          }
        }
      }
      return total;
    }
  }

  private final class Direct {
    private final int mSide;
    private final int mSize;
    private final int[] mBoard;
    private final int[] mAtEnd;
    private final int[][] mWindows;
    private final int[] mRemaining;
    private long mSmall = 0;
    private Z mLarge = Z.ZERO;

    private Direct(final int side) {
      mSide = side;
      mSize = Math.multiplyExact(side, side);
      mBoard = new int[mSize];
      mAtEnd = new int[mSize];
      mWindows = new int[mSize][];
      final int windowSide = side - mThickness;
      final int m = mThickness + 1;
      mRemaining = new int[m * m];
      Arrays.fill(mRemaining, mSum);
      Arrays.fill(mAtEnd, -1);
      for (int r = 0; r < side; ++r) {
        for (int c = 0; c < side; ++c) {
          final int[] ids = new int[m * m];
          int len = 0;
          final int pos = r * side + c;
          for (int a = Math.max(0, r - windowSide + 1); a <= Math.min(r, mThickness); ++a) {
            for (int b = Math.max(0, c - windowSide + 1); b <= Math.min(c, mThickness); ++b) {
              final int j = a * m + b;
              ids[len++] = j;
              if (r == a + windowSide - 1 && c == b + windowSide - 1) {
                mAtEnd[pos] = j;
              }
            }
          }
          mWindows[pos] = Arrays.copyOf(ids, len);
        }
      }
    }

    private boolean equalNeighbor(final int pos) {
      final int x = mBoard[pos];
      return pos >= mSide && mBoard[pos - mSide] == x || pos + mSide < mSize && mBoard[pos + mSide] == x
        || pos % mSide > 0 && mBoard[pos - 1] == x || pos % mSide + 1 < mSide && mBoard[pos + 1] == x;
    }

    private void search(final int pos) {
      if (pos == mSize) {
        if (equalNeighbor(pos - 1)) {
          if (mSmall == Long.MAX_VALUE) {
            mLarge = mLarge.add(mSmall);
            mSmall = 0;
          }
          ++mSmall;
        }
        return;
      }
      final int end = mAtEnd[pos];
      final int want = end < 0 ? -1 : mRemaining[end];
      int max = mSum;
      for (final int w : mWindows[pos]) {
        max = Math.min(max, mRemaining[w]);
      }
      for (final int x : mSquare) {
        if (x > max) {
          break;
        }
        if (end < 0 || x == want) {
          mBoard[pos] = x;
          if ((pos < mSide || equalNeighbor(pos - mSide))
            && (pos < mSize - mSide || pos % mSide == 0 || equalNeighbor(pos - 1))) {
            for (final int w : mWindows[pos]) {
              mRemaining[w] -= x;
            }
            search(pos + 1);
            for (final int w : mWindows[pos]) {
              mRemaining[w] += x;
            }
          }
        }
      }
    }

    private Z count() {
      search(0);
      return mLarge.add(mSmall);
    }
  }

  Z count(final int n) {
    final int fields = (mThickness + 1) * (mThickness + 1);
    // Top and bottom halves overlap in the middle row. Reversing the d
    // exterior row vectors gives the exact opposite required by sliding
    // the window. Subtract the shared row once when joining their sums.
    return n >= 2 * mThickness + 1 && (long) n * mBits <= Long.SIZE && fields * mCostBits < Long.SIZE
      ? new Halves(n).count() : new Direct(n).count();
  }

  @Override
  public Z next() {
    return count(++mN);
  }
}
