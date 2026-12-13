package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays in which each positive entry needs at least a specified number of neighbors no smaller than itself.
 * @author Gregory Morse
 */
public class OrderedNeighborArray extends UpperLeftTriangle {

  /** Available neighborhoods and minimum support counts. */
  public enum Rule {
    /** One orthogonal neighbor. */
    ORTHOGONAL,
    /** Two orthogonal neighbors. */
    TWO_ORTHOGONAL,
    /** One of the northwest, east and south neighbors. */
    NW_E_S
  }

  private final int mMax;
  private final int mRequired;
  private final boolean mDiagonal;
  private final int mNeedBits;
  private final int mNeedMask;
  private final int mCellBits;
  private final int mCellMask;
  private final boolean mPack;
  private final Map<Integer, MemorySequence> mStrips = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param max largest cell value in the range 0 to 7
   * @param rule neighborhood rule
   */
  public OrderedNeighborArray(final int max, final Rule rule) {
    this(max, rule, true);
  }

  OrderedNeighborArray(final int max, final Rule rule, final boolean pack) {
    super(1);
    if (max < 1 || max > 7) {
      throw new IllegalArgumentException("Invalid largest cell value " + max);
    }
    mMax = max;
    mRequired = rule == Rule.TWO_ORTHOGONAL ? 2 : 1;
    mDiagonal = rule == Rule.NW_E_S;
    mNeedBits = mRequired;
    mNeedMask = (1 << mNeedBits) - 1;
    mCellBits = Integer.SIZE - Integer.numberOfLeadingZeros(max) + mNeedBits;
    mCellMask = (1 << mCellBits) - 1;
    mPack = pack;
    hasRAM(true);
  }

  private MemorySequence strip(final int width) {
    return mPack && width <= Long.SIZE / mCellBits ? new PackedStrip(width) : new WideStrip(width);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    if (i == 0 || j == 0) {
      return Z.ONE;
    }
    // Transposition preserves both the orthogonal and the NW/E/S rules.
    return mStrips.computeIfAbsent(Math.min(i, j), this::strip).a(Math.max(i, j) - 1);
  }

  private abstract class Strip<K> extends MemorySequence {
    private final int mWidth;
    private Map<K, Z> mProfile;

    private Strip(final int width, final K empty) {
      mWidth = width;
      mProfile = Map.of(empty, Z.ONE);
    }

    protected abstract int cell(K profile, int col);

    protected abstract K flip(K profile, int col, int bits);

    protected abstract boolean complete(K profile);

    private void directed(final Map<K, Z> next, final K profile, final Z count, final int c) {
      final int above = cell(profile, c);
      final int min = (above & mNeedMask) == 0 ? 0 : above >>> mNeedBits;
      // Scanning right to left leaves northwest in the previous row and
      // east in the current row. Only the south witness can still be missing.
      final int northwest = c == 0 ? 0 : cell(profile, c - 1) >>> mNeedBits;
      final int east = c + 1 == mWidth ? 0 : cell(profile, c + 1) >>> mNeedBits;
      final int supported = Math.max(northwest, east);
      for (int x = min; x <= mMax; ++x) {
        final int value = (x << mNeedBits) | (x > supported ? 1 : 0);
        next.merge(flip(profile, c, above ^ value), count, Z::add);
      }
    }

    private void orthogonal(final Map<K, Z> next, final K profile, final Z count, final int c) {
      final int above = cell(profile, c);
      final int north = above >>> mNeedBits;
      final int left = c == 0 ? 0 : cell(profile, c - 1);
      final int west = left >>> mNeedBits;
      final int pending = left & mNeedMask;
      final int min = Math.max((above & mNeedMask) == 0 ? 0 : north, pending > 1 ? west : 0);
      for (int x = min; x <= mMax; ++x) {
        // Outside neighbors behave as color zero, which can never witness
        // a positive cell. Zero cells have no requirement.
        final int needed = x == 0 ? 0 : Math.max(0, mRequired - (west >= x ? 1 : 0) - (north >= x ? 1 : 0));
        if (c + 1 != mWidth || needed <= 1) {
          K dest = flip(profile, c, above ^ ((x << mNeedBits) | needed));
          if (pending > 0 && x >= west) {
            dest = flip(dest, c - 1, pending ^ (pending - 1));
          }
          next.merge(dest, count, Z::add);
        }
      }
    }

    @Override
    protected Z computeNext() {
      // A completed column can have only its south witness pending. In an
      // orthogonal row the latest cell may also need its east witness.
      for (int col = 0; col < mWidth; ++col) {
        final int c = mDiagonal ? mWidth - 1 - col : col;
        final Map<K, Z> next = new HashMap<>();
        for (final Map.Entry<K, Z> e : mProfile.entrySet()) {
          if (mDiagonal) {
            directed(next, e.getKey(), e.getValue(), c);
          } else {
            orthogonal(next, e.getKey(), e.getValue(), c);
          }
        }
        mProfile = next;
      }
      Z total = Z.ZERO;
      for (final Map.Entry<K, Z> e : mProfile.entrySet()) {
        if (complete(e.getKey())) {
          total = total.add(e.getValue());
        }
      }
      return total;
    }
  }

  private final class PackedStrip extends Strip<Long> {
    private final long mNeeds;

    private PackedStrip(final int width) {
      super(width, 0L);
      long needs = 0;
      for (int c = 0; c < width; ++c) {
        needs |= (long) mNeedMask << (c * mCellBits);
      }
      mNeeds = needs;
    }

    @Override
    protected int cell(final Long profile, final int col) {
      return (int) (profile >>> (col * mCellBits)) & mCellMask;
    }

    @Override
    protected Long flip(final Long profile, final int col, final int bits) {
      return profile ^ ((long) bits << (col * mCellBits));
    }

    @Override
    protected boolean complete(final Long profile) {
      return (profile & mNeeds) == 0;
    }
  }

  private final class WideStrip extends Strip<Z> {
    private final Z[][] mChange;
    private final Z mNeeds;

    private WideStrip(final int width) {
      super(width, Z.ZERO);
      mChange = new Z[width][mCellMask + 1];
      Z needs = Z.ZERO;
      for (int c = 0; c < width; ++c) {
        for (int x = 0; x <= mCellMask; ++x) {
          mChange[c][x] = Z.valueOf(x).shiftLeft((long) c * mCellBits);
        }
        needs = needs.or(mChange[c][mNeedMask]);
      }
      mNeeds = needs;
    }

    @Override
    protected int cell(final Z profile, final int col) {
      return profile.shiftRight((long) col * mCellBits).intValue() & mCellMask;
    }

    @Override
    protected Z flip(final Z profile, final int col, final int bits) {
      return profile.xor(mChange[col][bits]);
    }

    @Override
    protected boolean complete(final Z profile) {
      return profile.and(mNeeds).isZero();
    }
  }
}
