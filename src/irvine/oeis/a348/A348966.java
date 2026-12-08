package irvine.oeis.a348;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A348966 Variation on the Inventory Sequence A342585: record the number of occurrences of the pair sum of all adjacent terms until 0 is recorded, then restart the count from 0. Start with a(0) = 0. See the Comments.
 * adjacent terms until 0 is recorded, then restart the count from 0. Start with a(0) = 0. See the Comments.
 * @author Gregory Morse
 */
public class A348966 extends AbstractSequence {

  /** Construct the sequence. */
  public A348966() {
    super(0);
  }

  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mValue = Z.ZERO;
  private Z mPrevious = null;
  @Override
  public Z next() {
    final Z count = mCounts.getOrDefault(mValue, Z.ZERO);
    if (mPrevious != null) {
      mCounts.merge(count.add(mPrevious), Z.ONE, Z::add);
    }
    mPrevious = count;
    mValue = count.isZero() ? Z.ZERO : mValue.add(1);
    return count;
  }
}
