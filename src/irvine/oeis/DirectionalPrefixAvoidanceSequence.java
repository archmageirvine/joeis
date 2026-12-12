package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays avoiding specified offsets of directional prefix sums.
 * The directions are left, above, northwest and northeast.
 * @author Gregory Morse
 */
public class DirectionalPrefixAvoidanceSequence extends Sequence1 {

  @FunctionalInterface
  private interface EntryVisitor<T> {
    void accept(T state, long small, Z large);
  }

  private interface StateCounts<T> {
    int size();

    void add(T state, long small, Z large);

    void visit(EntryVisitor<T> visitor);

    Z total();
  }

  private static final class LongStateCounts implements StateCounts<Long> {
    private long[] mKeys;
    private long[] mSmall;
    private Z[] mLarge;
    private int mSize;

    LongStateCounts(final int expected) {
      int capacity = 16;
      while (capacity * 3L / 4 < expected) {
        capacity = Math.multiplyExact(capacity, 2);
      }
      mKeys = new long[capacity];
      mSmall = new long[capacity];
    }

    private int slot(final long key) {
      long h = key;
      h = (h ^ (h >>> 33)) * 0xff51afd7ed558ccdL;
      h = (h ^ (h >>> 33)) * 0xc4ceb9fe1a85ec53L;
      final int mask = mSmall.length - 1;
      int slot = (int) (h ^ (h >>> 33)) & mask;
      while (mSmall[slot] != 0 && mKeys[slot] != key) {
        slot = (slot + 1) & mask;
      }
      return slot;
    }

    private void expand() {
      final long[] keys = mKeys;
      final long[] small = mSmall;
      final Z[] large = mLarge;
      final int capacity = Math.multiplyExact(small.length, 2);
      mKeys = new long[capacity];
      mSmall = new long[capacity];
      mLarge = large == null ? null : new Z[capacity];
      for (int i = 0; i < small.length; ++i) {
        if (small[i] != 0) {
          final int target = slot(keys[i]);
          mKeys[target] = keys[i];
          mSmall[target] = small[i];
          if (small[i] < 0) {
            mLarge[target] = large[i];
          }
        }
      }
    }

    @Override
    public int size() {
      return mSize;
    }

    @Override
    public void add(final Long state, final long small, final Z large) {
      int i = slot(state);
      if (mSmall[i] == 0) {
        if (mSize == mSmall.length - mSmall.length / 4) {
          expand();
          i = slot(state);
        }
        mKeys[i] = state;
        ++mSize;
      }
      if (large == null && mSmall[i] >= 0 && small <= Long.MAX_VALUE - mSmall[i]) {
        mSmall[i] += small;
      } else {
        if (mLarge == null) {
          mLarge = new Z[mSmall.length];
        }
        final Z old = mSmall[i] < 0 ? mLarge[i] : Z.valueOf(mSmall[i]);
        mLarge[i] = large == null ? old.add(small) : old.add(large);
        mSmall[i] = -1;
      }
    }

    @Override
    public void visit(final EntryVisitor<Long> visitor) {
      for (int i = 0; i < mSmall.length; ++i) {
        if (mSmall[i] > 0) {
          visitor.accept(mKeys[i], mSmall[i], null);
        } else if (mSmall[i] < 0) {
          visitor.accept(mKeys[i], 0, mLarge[i]);
        }
      }
    }

    @Override
    public Z total() {
      Z total = Z.ZERO;
      long small = 0;
      for (int i = 0; i < mSmall.length; ++i) {
        if (mSmall[i] < 0) {
          total = total.add(mLarge[i]);
        } else {
          if (mSmall[i] > Long.MAX_VALUE - small) {
            total = total.add(small);
            small = 0;
          }
          small += mSmall[i];
        }
      }
      return total.add(small);
    }
  }

  private static final class WideStateCounts implements StateCounts<Z> {
    private final Map<Z, Z> mCounts = new HashMap<>();

    @Override
    public int size() {
      return mCounts.size();
    }

    @Override
    public void add(final Z state, final long small, final Z large) {
      mCounts.merge(state, large == null ? Z.valueOf(small) : large, Z::add);
    }

    @Override
    public void visit(final EntryVisitor<Z> visitor) {
      mCounts.forEach((state, count) -> visitor.accept(state, 0, count));
    }

    @Override
    public Z total() {
      Z total = Z.ZERO;
      for (final Z count : mCounts.values()) {
        total = total.add(count);
      }
      return total;
    }
  }

  private abstract static class Packing<T> {
    protected final int mBits;
    protected final int mWidthBits;
    protected final int mNorthwest;
    protected final int mNortheast;
    protected final int mLeft;
    protected final int mField;

    Packing(final int width, final int bits, final boolean nw, final boolean ne) {
      mBits = bits;
      mWidthBits = Math.multiplyExact(width, bits);
      mNorthwest = nw ? mWidthBits : -1;
      mNortheast = ne ? Math.multiplyExact(mWidthBits, nw ? 2 : 1) : -1;
      mLeft = Math.multiplyExact(mWidthBits, 1 + (nw ? 1 : 0) + (ne ? 1 : 0));
      mField = (1 << bits) - 1;
    }

    abstract T zero();

    abstract int digit(T state, int position);

    abstract T change(T state, int position, int difference);

    abstract T roll(T state);

    abstract StateCounts<T> states(int expected);
  }

  private static final class LongPacking extends Packing<Long> {
    private final long mNorthMask;
    private final long mNwShifted;
    private final long mNeShifted;

    LongPacking(final int width, final int bits, final boolean nw, final boolean ne) {
      super(width, bits, nw, ne);
      mNorthMask = (1L << mWidthBits) - 1;
      final long nwMask = nw ? mNorthMask << mNorthwest : 0;
      final long neMask = ne ? mNorthMask << mNortheast : 0;
      mNwShifted = (nwMask << bits) & nwMask;
      mNeShifted = (neMask >>> bits) & neMask;
    }

    @Override
    Long zero() {
      return 0L;
    }

    @Override
    int digit(final Long state, final int position) {
      return (int) (state >>> position) & mField;
    }

    @Override
    Long change(final Long state, final int position, final int difference) {
      if (difference == 0) {
        return state;
      }
      return state ^ ((long) difference << position);
    }

    @Override
    Long roll(final Long state) {
      return (state & mNorthMask) | ((state << mBits) & mNwShifted) | ((state >>> mBits) & mNeShifted);
    }

    @Override
    StateCounts<Long> states(final int expected) {
      return new LongStateCounts(expected);
    }
  }

  private static final class WidePacking extends Packing<Z> {
    private final Z mNorthMask;
    private final Z mNwShifted;
    private final Z mNeShifted;

    WidePacking(final int width, final int bits, final boolean nw, final boolean ne) {
      super(width, bits, nw, ne);
      mNorthMask = Z.ONE.shiftLeft(mWidthBits).subtract(1);
      final Z nwMask = nw ? mNorthMask.shiftLeft(mNorthwest) : Z.ZERO;
      final Z neMask = ne ? mNorthMask.shiftLeft(mNortheast) : Z.ZERO;
      mNwShifted = nwMask.shiftLeft(bits).and(nwMask);
      mNeShifted = neMask.shiftRight(bits).and(neMask);
    }

    @Override
    Z zero() {
      return Z.ZERO;
    }

    @Override
    int digit(final Z state, final int position) {
      return state.shiftRight(position).intValue() & mField;
    }

    @Override
    Z change(final Z state, final int position, final int difference) {
      return difference == 0 ? state : state.xor(Z.valueOf(difference).shiftLeft(position));
    }

    @Override
    Z roll(final Z state) {
      return state.and(mNorthMask).or(state.shiftLeft(mBits).and(mNwShifted)).or(state.shiftRight(mBits).and(mNeShifted));
    }

    @Override
    StateCounts<Z> states(final int expected) {
      return new WideStateCounts();
    }
  }

  private static final class Transfer<T> {
    private final int mWidth;
    private final int mQ;
    private final int mWestShift;
    private final int mNorthShift;
    private final int mNorthwestShift;
    private final int mNortheastShift;
    private final boolean mReverse;
    private final Packing<T> mPack;
    private StateCounts<T> mStates;
    private boolean mFirst = true;

    Transfer(final int width, final int modulus, final int left, final int above, final int nw, final int ne,
             final boolean transpose, final Packing<T> pack) {
      mWidth = width;
      mQ = modulus;
      mWestShift = transpose ? above : left;
      mNorthShift = transpose ? left : above;
      mNorthwestShift = nw;
      mNortheastShift = ne;
      mReverse = transpose && ne >= 0;
      mPack = pack;
      mStates = pack.states(1);
      mStates.add(pack.zero(), 1, null);
    }

    private StateCounts<T> row(final boolean terminal) {
      StateCounts<T> states = mStates;
      for (int c = 0; c < mWidth; ++c) {
        final StateCounts<T> next = mPack.states(states.size());
        final int north = c * mPack.mBits;
        final int nw = mPack.mNorthwest + north;
        final int ne = mPack.mNortheast + north;
        final boolean starts = mFirst || c == mWidth - 1;
        final boolean ends = terminal || c == 0;
        states.visit((state, small, large) -> {
          final int l = mPack.digit(state, mPack.mLeft);
          final int u = mPack.digit(state, north);
          final int a = mNorthwestShift < 0 ? 0 : mPack.digit(state, nw);
          final int b = mNortheastShift < 0 ? 0 : mPack.digit(state, ne);
          int forbidden = (1 << ((l + mWestShift) % mQ)) | (1 << ((u + mNorthShift) % mQ));
          if (mNorthwestShift >= 0) {
            forbidden |= 1 << ((a + mNorthwestShift) % mQ);
          }
          if (mNortheastShift >= 0 && !mReverse) {
            forbidden |= 1 << ((b + mNortheastShift) % mQ);
          }
          for (int x = 0; x < mQ; ++x) {
            if ((forbidden & (1 << x)) != 0) {
              continue;
            }
            T out = mPack.change(state, mPack.mLeft, l ^ ((l + x) % mQ));
            out = mPack.change(out, north, u ^ ((u + x) % mQ));
            if (mNorthwestShift >= 0) {
              out = mPack.change(out, nw, a ^ ((a + x) % mQ));
            }
            if (mReverse) {
              // Transposition reverses the order on antidiagonals. Store
              // the remaining sum, and verify that it is zero at the end.
              if (ends) {
                if ((starts || b == x) && x != mNortheastShift) {
                  next.add(mPack.change(out, ne, b), small, large);
                }
              } else if (starts) {
                for (int remaining = 0; remaining < mQ; ++remaining) {
                  if (x != (remaining + mNortheastShift) % mQ) {
                    next.add(mPack.change(out, ne, b ^ remaining), small, large);
                  }
                }
              } else {
                final int remaining = (b + mQ - x) % mQ;
                if (x != (remaining + mNortheastShift) % mQ) {
                  next.add(mPack.change(out, ne, b ^ remaining), small, large);
                }
              }
            } else {
              if (mNortheastShift >= 0) {
                out = mPack.change(out, ne, b ^ ((b + x) % mQ));
              }
              next.add(out, small, large);
            }
          }
        });
        states = next;
      }
      return states;
    }

    private Z next() {
      final Z finished = mReverse ? row(true).total() : null;
      final StateCounts<T> extended = row(false);
      final StateCounts<T> rolled = mPack.states(Math.min(extended.size(), (int) Math.min(Integer.MAX_VALUE, 2L * mStates.size())));
      extended.visit((state, small, large) -> rolled.add(mPack.roll(state), small, large));
      mStates = rolled;
      mFirst = false;
      return finished == null ? rolled.total() : finished;
    }
  }

  private final Transfer<?> mTransfer;
  private final OrthogonalPrefixTransfer mDense;

  /**
   * Count strips of a fixed transverse width.
   * @param width transverse width
   * @param modulus number of available values
   * @param left forbidden offset for the left prefix
   * @param above forbidden offset for the column prefix
   * @param nw forbidden offset for the northwest prefix, or -1
   * @param ne forbidden offset for the northeast prefix, or -1
   * @param transpose whether the fixed dimension is the number of rows
   */
  protected DirectionalPrefixAvoidanceSequence(final int width, final int modulus, final int left, final int above,
                                               final int nw, final int ne, final boolean transpose) {
    final int bits = Integer.SIZE - Integer.numberOfLeadingZeros(modulus - 1);
    final long length = ((long) width * (1 + (nw < 0 ? 0 : 1) + (ne < 0 ? 0 : 1)) + 1) * bits;
    mDense = nw < 0 && ne < 0
      ? OrthogonalPrefixTransfer.create(width, modulus, transpose ? above : left, transpose ? left : above) : null;
    mTransfer = mDense != null ? null : length <= 63
      ? new Transfer<>(width, modulus, left, above, nw, ne, transpose, new LongPacking(width, bits, nw >= 0, ne >= 0))
      : new Transfer<>(width, modulus, left, above, nw, ne, transpose, new WidePacking(width, bits, nw >= 0, ne >= 0));
  }

  @Override
  public Z next() {
    return mDense == null ? mTransfer.next() : mDense.next();
  }

  /**
   * Count a rectangular array.
   * @param rows number of rows
   * @param cols number of columns
   * @param modulus number of available values
   * @param left forbidden offset for the left prefix
   * @param above forbidden offset for the column prefix
   * @param nw forbidden offset for the northwest prefix, or -1
   * @param ne forbidden offset for the northeast prefix, or -1
   * @return the number of arrays
   */
  public static Z count(final int rows, final int cols, final int modulus, final int left, final int above, final int nw, final int ne) {
    return new DirectionalPrefixAvoidanceSequence(Math.min(rows, cols), modulus, left, above, nw, ne, rows < cols)
      .skip(Math.max(rows, cols) - 1L).next();
  }

  /** The rectangular counts read by antidiagonals. */
  public static class Table extends UpperLeftTriangle {
    private final MemoryFunction2<Integer, MemorySequence> mStrips = new MemoryFunction2<>() {
      @Override
      protected MemorySequence compute(final Integer transpose, final Integer width) {
        return MemorySequence.cachedSequence(new DirectionalPrefixAvoidanceSequence(width, mQ, mLeft, mAbove, mNw, mNe, transpose != 0));
      }
    };
    private final int mQ;
    private final int mLeft;
    private final int mAbove;
    private final int mNw;
    private final int mNe;

    /**
     * Count rectangles with both dimensions starting at one.
     * @param modulus number of available values
     * @param left forbidden offset for the left prefix
     * @param above forbidden offset for the column prefix
     * @param nw forbidden offset for the northwest prefix, or -1
     * @param ne forbidden offset for the northeast prefix, or -1
     */
    protected Table(final int modulus, final int left, final int above, final int nw, final int ne) {
      super(1);
      mQ = modulus;
      mLeft = left;
      mAbove = above;
      mNw = nw;
      mNe = ne;
      hasRAM(true);
    }

    @Override
    public Z matrixElement(final int rows, final int cols) {
      return mStrips.get(rows < cols ? 1 : 0, Math.min(rows, cols)).a(Math.max(rows, cols) - 1);
    }
  }
}
