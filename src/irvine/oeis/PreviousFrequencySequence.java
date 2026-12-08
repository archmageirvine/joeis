package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.array.DynamicIntArray;

/**
 * Add the frequencies of the two preceding values, or report the new value's frequency.
 * @author Gregory Morse
 */
public class PreviousFrequencySequence extends Sequence0 {

  private final DynamicIntArray mCounts = new DynamicIntArray();
  private final boolean mFrequency;
  private int mOlder = 0;
  private int mPrevious = 0;
  private int mSeed = 0;

  /** Construct the stream of sums. */
  public PreviousFrequencySequence() {
    this(false);
  }

  /**
   * Construct the stream of sums or of associated frequencies.
   * @param frequency true to generate frequencies
   */
  protected PreviousFrequencySequence(final boolean frequency) {
    mFrequency = frequency;
  }

  @Override
  public Z next() {
    final int v = mSeed < 2 ? mSeed++ : Math.addExact(mCounts.get(mPrevious), mCounts.get(mOlder));
    final int count = mCounts.increment(v);
    mOlder = mPrevious;
    mPrevious = v;
    return Z.valueOf(mFrequency ? count : v);
  }
}
