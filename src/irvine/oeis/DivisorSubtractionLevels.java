package irvine.oeis;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.util.array.DynamicIntArray;

/**
 * Levels of the tree with parent x - tau(x) and root zero.
 * @author Gregory Morse
 */
public final class DivisorSubtractionLevels {

  // tau(x) <= 2 sqrt(x) < 2^17 for every positive int.
  private static final int SIZE = 1 << 17;
  private final SegmentedMultiplicativeSieve mSieve = new SegmentedMultiplicativeSieve(SIZE, (p, e) -> e + 1);
  private final int[] mDepth = new int[SIZE];
  private final DynamicIntArray mFirst = new DynamicIntArray();
  private final DynamicIntArray mLast = new DynamicIntArray();
  private final DynamicIntArray mCount = new DynamicIntArray();
  private int mN;
  private int mLevel = -1;
  private int mMax;

  /** Construct the tree. */
  public DivisorSubtractionLevels() {
    mCount.set(0, 1);
  }

  private void advance() {
    mN = Math.incrementExact(mN);
    final int i = (mN - 1) % SIZE;
    if (i == 0) {
      mSieve.sieve(mN, 1);
    }
    final int parent = mN - (int) mSieve.value(i);
    final int depth = mDepth[parent % SIZE] + 1;
    mDepth[mN % SIZE] = depth;
    if (mCount.get(depth) == 0) {
      mFirst.set(depth, mN);
    }
    mCount.increment(depth);
    mLast.set(depth, mN);
  }

  /**
   * Get a depth in nondecreasing argument order.
   * @param n vertex
   * @return distance to the root
   */
  public int depth(final int n) {
    if (n < mN) {
      throw new IllegalArgumentException();
    }
    while (mN < n) {
      advance();
    }
    return mDepth[n % SIZE];
  }

  /** Advance to the next complete level. */
  public void nextLevel() {
    // Every child of x <= mMax satisfies y <= mMax + 2 + 2 sqrt(mMax + 1).
    if (++mLevel > 0) {
      final long bound = mMax + 2L + (long) Math.sqrt(4L * (mMax + 1L));
      while (mN < bound) {
        advance();
      }
      mMax = Math.max(mMax, last());
    }
  }

  /** Current level number. */
  public int level() {
    return mLevel;
  }

  /** First vertex of the current level. */
  public int first() {
    return mFirst.get(mLevel);
  }

  /** Last vertex of the current level. */
  public int last() {
    return mLast.get(mLevel);
  }

  /** Number of vertices on the current level. */
  public int size() {
    return mCount.get(mLevel);
  }

  /** Largest vertex up to and including the current level. */
  public int maximum() {
    return mMax;
  }
}
