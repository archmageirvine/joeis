package irvine.oeis.base;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.Pair;

/**
 * Counts on binary population-count or run-count beanstalk segments.
 * @author Gregory Morse
 */
public class BinaryDescentSequence extends AbstractSequence {

  /** Statistic of the visited integers. */
  protected enum Count {
    /** All visits. */
    STEPS,
    /** Even integers. */
    EVEN,
    /** Odd integers. */
    ODD,
    /** Even binary weight. */
    EVIL,
    /** Odd binary weight. */
    ODIOUS,
    /** Residue 0 modulo 4. */
    MULTIPLES_OF_FOUR,
    /** Residue 2 modulo 4. */
    TWO_MOD_FOUR;

    private boolean test(final int tail, final int parity) {
      switch (this) {
        case EVEN:
          return (tail & 1) == 0;
        case ODD:
          return (tail & 1) == 1;
        case EVIL:
          return parity == 0;
        case ODIOUS:
          return parity == 1;
        case MULTIPLES_OF_FOUR:
          return tail == 0;
        case TWO_MOD_FOUR:
          return tail == 2;
        default:
          return true;
      }
    }
  }

  private final Map<List<Integer>, Pair<Integer, Z>> mBlocks = new HashMap<>();
  private final boolean mRuns;
  private final Count mCount;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param runs whether to subtract the number of binary runs instead of the population count
   * @param count statistic to count
   */
  protected BinaryDescentSequence(final int offset, final boolean runs, final Count count) {
    super(offset);
    mN = offset - 1;
    mRuns = runs;
    mCount = count;
  }

  // The key describes the leading prefix and the deficit from the top of
  // the dyadic block. Return the deficit below its bottom and the count.
  private Pair<Integer, Z> descend(final int width, final int weight, final int tail, final int parity, final int deficit) {
    if (width < Integer.SIZE - 1 && deficit >= 1 << width) {
      return new Pair<>(deficit - (1 << width) + 1, Z.ZERO);
    }
    if (width == 0) {
      return new Pair<>(weight, mCount.test(tail, parity) ? Z.ONE : Z.ZERO);
    }
    final List<Integer> key = List.of(width, weight, tail, parity, deficit);
    final Pair<Integer, Z> cached = mBlocks.get(key);
    if (cached != null) {
      return cached;
    }
    final int last = tail & 1;
    final int shift = (tail << 1) & 3;
    final int lowerEntry;
    Z count = Z.ZERO;
    if (width >= Integer.SIZE || deficit < 1 << (width - 1)) {
      final Pair<Integer, Z> upper = descend(width - 1, weight + (mRuns ? 1 - last : 1), shift | 1, parity ^ 1, deficit);
      lowerEntry = upper.left() - 1;
      count = upper.right();
    } else {
      lowerEntry = deficit - (1 << (width - 1));
    }
    final Pair<Integer, Z> lower = descend(width - 1, weight + (mRuns ? last : 0), shift, parity, lowerEntry);
    final Pair<Integer, Z> result = new Pair<>(lower.left(), count.add(lower.right()));
    mBlocks.put(key, result);
    return result;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return mCount.test(0, 0) ? Z.ONE : Z.ZERO;
    }
    // The popcount segment endpoints are both odd for positive n, so
    // exchanging endpoints does not change either parity count.
    return descend(mN, 1, 1, 1, mRuns ? 1 : 0).right();
  }
}
