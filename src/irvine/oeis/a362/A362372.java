package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicLongArray;

/**
 * A362372 Inventory of powers. Initialize the sequence with '1'. Then record the number of powers of 1 thus far, then do the same for powers of 2 (2, 4, 8, ...), powers of 3, etc. When the count is zero, do not record a zero; rather start the inventory again with the powers of 1.
 * @author Gregory Morse
 */
public class A362372 extends Sequence0 {

  private final DynamicLongArray mCounts = new DynamicLongArray();
  private int mK = 0;

  @Override
  public Z next() {
    long t = 1;
    if (mK > 0) {
      t = mCounts.get(mK);
      if (mK > 1) {
        for (long j = (long) mK * mK; j < mCounts.length(); j *= mK) {
          t += mCounts.get((int) j);
        }
      }
      if (t == 0) {
        mK = 1;
        t = mCounts.get(1);
      }
    }
    ++mK;
    mCounts.increment(Math.toIntExact(t));
    return Z.valueOf(t);
  }
}
