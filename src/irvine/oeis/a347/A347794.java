package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicLongArray;

/**
 * A347794 The "Look and Say" version of the Inventory sequence A342585.
 * @author Gregory Morse
 */
public class A347794 extends Sequence0 {
  private final DynamicLongArray mCounts = new DynamicLongArray();
  private int mLabel = 0;
  private int mPrevious = 0;
  private boolean mEmitLabel = true;

  @Override
  public Z next() {
    mEmitLabel = !mEmitLabel;
    if (!mEmitLabel) {
      mCounts.increment(mPrevious);
      return Z.valueOf(mPrevious);
    }
    final long count = mCounts.get(mLabel);
    mCounts.increment(Math.toIntExact(count));
    mPrevious = mLabel;
    mLabel = count == 0 ? 0 : mLabel + 1;
    return Z.valueOf(count);
  }
}
