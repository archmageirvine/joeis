package irvine.oeis.a359;

import java.util.HashMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359010 Variant of the inventory sequence: Record the number of terms whose value occurs once thus far in the sequence, then the number of terms whose value occurs twice thus far, and so on; a row ends when a 0 that would repeat infinitely is reached.
 * @author Gregory Morse
 */
public class A359010 extends Sequence1 {

  private final HashMap<Long, Long> mCounts = new HashMap<>();
  private long mK = 1;
  private long mMaxNonzero = 0;

  @Override
  public Z next() {
    long t = 0;
    for (final long count : mCounts.values()) {
      if (count == mK) {
        t += count;
      }
    }
    final long f = mCounts.merge(t, 1L, Long::sum);
    if (t != 0) {
      mMaxNonzero = Math.max(mMaxNonzero, f);
    }
    mK = t == 0 && f >= mK && mMaxNonzero < mK ? 1 : mK + 1;
    return Z.valueOf(t);
  }
}
