package irvine.oeis;

import java.util.HashMap;
import java.util.Map;
import java.util.function.LongToIntFunction;

import irvine.math.z.Z;

/**
 * Match the k-th occurrence of each weight among indices with the k-th among values.
 * @author Gregory Morse
 */
public class GreedyWeightMatch extends AbstractSequence {

  private final Map<Integer, Long> mLast = new HashMap<>();
  private final LongToIntFunction mIndex;
  private final LongToIntFunction mValue;
  private long mN;

  /**
   * Construct the sequence.
   * @param offset first index and least candidate
   * @param index weight of the index
   * @param value weight of the candidate
   */
  protected GreedyWeightMatch(final int offset, final LongToIntFunction index, final LongToIntFunction value) {
    super(offset);
    mIndex = index;
    mValue = value;
    mN = offset;
  }

  @Override
  public Z next() {
    final int weight = mIndex.applyAsInt(mN++);
    long t = mLast.getOrDefault(weight, getOffset() - 1L);
    do {
      t = Math.incrementExact(t);
    } while (mValue.applyAsInt(t) != weight);
    mLast.put(weight, t);
    return Z.valueOf(t);
  }
}
