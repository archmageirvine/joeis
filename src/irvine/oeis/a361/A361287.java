package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicLongArray;

/**
 * A361287 A variant of the inventory sequence A342585: now a row ends when the number of occurrences of the largest term in the sequence thus far has been recorded.
 * @author Gregory Morse
 */
public class A361287 extends Sequence0 {
  private final DynamicLongArray mCounts = new DynamicLongArray();
  private int mLabel = 0;

  @Override
  public Z next() {
    final long count = mCounts.get(mLabel);
    mCounts.increment(Math.toIntExact(count));
    // Include the new term when determining the end of the row.
    mLabel = mLabel < mCounts.length() - 1 ? mLabel + 1 : 0;
    return Z.valueOf(count);
  }
}
