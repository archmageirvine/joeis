package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A384533 Inventory sequence starting a(1) = 1 and thereafter recording the number of terms which are the product of 0,1,2,... primes (taken with multiplicity). The count resets following a term = 0.
 * @author Gregory Morse
 */
public class A384533 extends Sequence1 {

  private final DynamicLongArray mCounts = new DynamicLongArray();
  private int mK = -1;

  @Override
  public Z next() {
    final long t = mK < 0 ? 1 : mCounts.get(mK);
    if (t == 0) {
      mK = 0;
    } else {
      mCounts.increment(Functions.BIG_OMEGA.i(t));
      ++mK;
    }
    return Z.valueOf(t);
  }
}
