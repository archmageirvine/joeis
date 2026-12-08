package irvine.math.lattice;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.function.LongPredicate;

/**
 * Synchronous lattice growth with permanent live cells and a birth interval within 1..2.
 * @author Gregory Morse
 */
public final class MonotoneLatticeGrowth {

  private static final int SATURATED = 3;
  private static final LongPredicate ALL = p -> true;

  private interface Contacts {
    int increase(long point);

    int count(long point);

    void saturate(long point);
  }

  private static final class SparseContacts implements Contacts {
    private final Map<Long, Integer> mCounts = new HashMap<>();

    @Override
    public int increase(final long point) {
      return mCounts.compute(point, (p, old) -> old == null ? 1 : Math.min(old + 1, SATURATED));
    }

    @Override
    public int count(final long point) {
      return mCounts.getOrDefault(point, 0);
    }

    @Override
    public void saturate(final long point) {
      mCounts.put(point, SATURATED);
    }
  }

  private static final class PackedContacts implements Contacts {
    private static final class Row {
      private final BitSet mLow = new BitSet();
      private final BitSet mHigh = new BitSet();

      private int increase(final int col) {
        if (mHigh.get(col)) {
          mLow.set(col);
          return SATURATED;
        }
        if (mLow.get(col)) {
          mLow.clear(col);
          mHigh.set(col);
          return 2;
        }
        mLow.set(col);
        return 1;
      }

      private int count(final int col) {
        return (mLow.get(col) ? 1 : 0) | (mHigh.get(col) ? 2 : 0);
      }

      private void saturate(final int col) {
        mLow.set(col);
        mHigh.set(col);
      }
    }

    private final Lattice mLattice;
    private Row[] mRows = new Row[16];

    private PackedContacts(final Lattice lattice) {
      mLattice = lattice;
    }

    private int index(final long point, final int axis) {
      final long x = mLattice.ordinate(point, axis);
      return Math.toIntExact((x << 1) ^ (x >> 63));
    }

    private Row row(final long point) {
      final int j = index(point, 1);
      if (j >= mRows.length) {
        mRows = Arrays.copyOf(mRows, Math.max(Math.addExact(j, 1), 2 * mRows.length));
      }
      if (mRows[j] == null) {
        mRows[j] = new Row();
      }
      return mRows[j];
    }

    @Override
    public int increase(final long point) {
      return row(point).increase(index(point, 0));
    }

    @Override
    public int count(final long point) {
      return row(point).count(index(point, 0));
    }

    @Override
    public void saturate(final long point) {
      row(point).saturate(index(point, 0));
    }
  }

  private final Lattice mLattice;
  private final Contacts mContacts;
  private final LongPredicate mDomain;
  private final int mMinBirth;
  private final int mMaxBirth;
  private long[] mFrontier;
  private long[] mNext = new long[16];
  private int mSize;

  /**
   * Construct the initial generation on an unrestricted lattice.
   * @param lattice lattice
   * @param minBirth least allowed live-neighbor count
   * @param maxBirth greatest allowed live-neighbor count
   * @param seeds distinct initial live cells
   */
  public MonotoneLatticeGrowth(final Lattice lattice, final int minBirth, final int maxBirth, final long... seeds) {
    this(lattice, minBirth, maxBirth, ALL, seeds);
  }

  /**
   * Construct the initial generation on an induced subset of a lattice.
   * @param lattice lattice
   * @param minBirth least allowed live-neighbor count
   * @param maxBirth greatest allowed live-neighbor count
   * @param domain predicate for cells in the subset
   * @param seeds distinct initial live cells
   */
  public MonotoneLatticeGrowth(final Lattice lattice, final int minBirth, final int maxBirth,
                              final LongPredicate domain, final long... seeds) {
    if (minBirth < 1 || minBirth > maxBirth || maxBirth >= SATURATED) {
      throw new IllegalArgumentException("Invalid birth interval");
    }
    mLattice = lattice;
    mMinBirth = minBirth;
    mMaxBirth = maxBirth;
    mDomain = domain;
    mContacts = lattice.dimension() == 2 ? new PackedContacts(lattice) : new SparseContacts();
    mFrontier = seeds.clone();
    mSize = seeds.length;
    for (final long p : seeds) {
      if (!domain.test(p) || mContacts.count(p) != 0) {
        throw new IllegalArgumentException("Invalid or duplicate seed");
      }
      mContacts.saturate(p);
    }
  }

  /** Advance the state by one generation. */
  public void advance() {
    int candidates = 0;
    for (int i = 0; i < mSize; ++i) {
      final long p = mFrontier[i];
      for (int j = 0; j < mLattice.neighbourCount(p); ++j) {
        final long q = mLattice.neighbour(p, j);
        if (mDomain.test(q) && mContacts.increase(q) == mMinBirth) {
          if (candidates == mNext.length) {
            mNext = Arrays.copyOf(mNext, Math.multiplyExact(2, candidates));
          }
          mNext[candidates++] = q;
        }
      }
    }
    mSize = 0;
    // Counts only increase. Each site crosses the lower threshold at most
    // once, and must still satisfy the upper threshold after all contacts.
    for (int i = 0; i < candidates; ++i) {
      final long p = mNext[i];
      if (mContacts.count(p) <= mMaxBirth) {
        mContacts.saturate(p);
        mNext[mSize++] = p;
      }
    }
    final long[] tmp = mFrontier;
    mFrontier = mNext;
    mNext = tmp.length == 0 ? new long[16] : tmp;
  }

  /**
   * Count cells born at the current stage.
   * @return the number of cells
   */
  public int size() {
    return mSize;
  }

  /**
   * Count cells born at the current stage in a specified subset.
   * @param predicate indicates which cells to count
   * @return the number of selected cells
   */
  public int size(final LongPredicate predicate) {
    int count = 0;
    for (int i = 0; i < mSize; ++i) {
      if (predicate.test(mFrontier[i])) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Return the cells born at the current stage.
   * @return the current frontier
   */
  public long[] frontier() {
    return Arrays.copyOf(mFrontier, mSize);
  }
}
