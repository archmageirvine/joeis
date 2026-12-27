package irvine.oeis.a307;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicBooleanArray;
import irvine.util.array.LongDynamicLongArray;

/**
 * A307750 Records in A307720.
 * @author Gregory Morse
 */
public class A307750 extends Sequence1 {
  private final LongDynamicBooleanArray mFull = new LongDynamicBooleanArray();
  private final Map<Long, Long> mCounts = new HashMap<>();
  private final LongDynamicLongArray mLower = new LongDynamicLongArray();
  private long mPrevious = 1;
  private long mLastProduct = 0;
  private long mRecord = 0;

  @Override
  public Z next() {
    if (mRecord == 0) {
      mRecord = 1;
      return Z.ONE;
    }
    while (true) {
      long k = Math.max(1, mLower.get(mPrevious));
      long product = Math.multiplyExact(mPrevious, k);
      while (mFull.isSet(product)) {
        ++k;
        product = Math.addExact(product, mPrevious);
      }
      mLower.set(mPrevious, k);
      final long remaining = product - mCounts.getOrDefault(product, 0L);
      if (remaining == 1 || product == mLastProduct) {
        // After the same edge is chosen twice it alternates until its quota is full.
        mFull.set(product);
        mCounts.remove(product);
        if ((remaining & 1) != 0) {
          mPrevious = k;
        }
      } else {
        mCounts.put(product, product - remaining + 1);
        mPrevious = k;
      }
      mLastProduct = product;
      if (k > mRecord) {
        mRecord = k;
        return Z.valueOf(k);
      }
    }
  }
}
