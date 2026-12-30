package irvine.oeis;

import java.util.function.Supplier;

import irvine.math.z.Z;

/**
 * Count terms of a strictly increasing sequence not exceeding n.
 * @author Gregory Morse
 */
public class RunningCountSequence extends AbstractSequence {

  private final Supplier<Sequence> mSource;
  private Sequence mCounts;

  /**
   * Construct the counting sequence.
   * @param offset first index to count from
   * @param source increasing sequence starting at or above the offset
   */
  public RunningCountSequence(final int offset, final Supplier<Sequence> source) {
    super(offset);
    mSource = source;
  }

  @Override
  public Z next() {
    if (mCounts == null) {
      mCounts = new PartialSumSequence(getOffset(), new CharacteristicFunction(getOffset(), mSource.get()));
    }
    return mCounts.next();
  }
}
