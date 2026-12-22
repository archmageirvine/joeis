package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.BiPredicate;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Generate numbers governed by a decimal digit-pair rule, optionally across term boundaries.
 * @author Gregory Morse
 */
public class DigitPairWalk extends AbstractSequence {
  private static final int ALL_DIGITS = 1023;
  private final List<PriorityQueue<Z>> mPending = new ArrayList<>();
  private final Z[] mHead = new Z[10];
  private final int[] mNext = new int[10];
  private final int mEnd;
  private final BiPredicate<Integer, Integer> mPair;
  private final int mSeed;
  private boolean mStart = true;
  private int mLast;

  /**
   * List admissible words in increasing order.
   * @param offset first sequence index
   * @param includeZero whether to include zero
   * @param pair rule for consecutive digits
   */
  protected DigitPairWalk(final int offset, final boolean includeZero, final BiPredicate<Integer, Integer> pair) {
    this(offset, includeZero ? -1 : -2, pair, d -> true);
  }

  /**
   * Begin with the designated seed, then select the least unused positive integer
   * satisfying the pair rule within the term and across the preceding boundary.
   * @param offset first sequence index
   * @param seed initial term, 0 or 1
   * @param pair rule for consecutive digits
   * @param end allowed final digit
   */
  protected DigitPairWalk(final int offset, final int seed, final BiPredicate<Integer, Integer> pair, final IntPredicate end) {
    super(offset);
    if (seed < -2 || seed > 1) {
      throw new IllegalArgumentException("Invalid seed");
    }
    mSeed = seed;
    mPair = pair;
    int terminals = 0;
    for (int d = 0; d < 10; ++d) {
      mPending.add(new PriorityQueue<>());
      if (end.test(d)) {
        terminals |= 1 << d;
      }
      for (int e = 0; e < 10; ++e) {
        if (pair.test(d, e)) {
          mNext[d] |= 1 << e;
        }
      }
    }
    mEnd = terminals;
    // Drop prefixes that cannot be extended to an allowed final digit.
    int productive = terminals;
    int old;
    do {
      old = productive;
      for (int d = 0; d < 10; ++d) {
        if ((mNext[d] & productive) != 0) {
          productive |= 1 << d;
        }
      }
    } while (old != productive && productive != ALL_DIGITS);
    for (int d = 0; d < 10; ++d) {
      mNext[d] &= productive;
    }
    for (int d = 1; d < 10; ++d) {
      if ((productive & (1 << d)) != 0) {
        mPending.get(d).add(Z.valueOf(d));
        mHead[d] = advance(d);
      }
    }
  }

  private Z advance(final int lead) {
    final PriorityQueue<Z> queue = mPending.get(lead);
    while (!queue.isEmpty()) {
      final Z value = queue.poll();
      final int last = (int) value.mod(10);
      int mask = mNext[last];
      final Z shifted = value.multiply(10);
      while (mask != 0) {
        queue.add(shifted.add(Integer.numberOfTrailingZeros(mask)));
        mask &= mask - 1;
      }
      if ((mEnd & (1 << last)) != 0 && (mSeed != 1 || !value.isOne())) {
        return value;
      }
    }
    return null;
  }

  @Override
  public Z next() {
    if (mStart) {
      mStart = false;
      if (mSeed >= -1) {
        mLast = Math.max(0, mSeed);
        return Z.valueOf(mLast);
      }
    }
    int lead = 0;
    for (int d = 1; d < 10; ++d) {
      if (mHead[d] != null && (mSeed < 0 || mPair.test(mLast, d))
        && (lead == 0 || mHead[d].compareTo(mHead[lead]) < 0)) {
        lead = d;
      }
    }
    if (lead == 0) {
      return null;
    }
    final Z result = mHead[lead];
    mHead[lead] = advance(lead);
    mLast = (int) result.mod(10);
    return result;
  }
}
