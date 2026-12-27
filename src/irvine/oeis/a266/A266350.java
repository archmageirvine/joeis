package irvine.oeis.a266;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A266350 Partial sums of f(n) = A192490(2n+1); least monotonic left inverse of A266409.
 * @author Gregory Morse
 */
public class A266350 extends Sequence1 {

  private final List<Long> mLudic = new ArrayList<>();
  private long mN = 0;

  @Override
  public Z next() {
    // After sieving by 2, the n-th candidate is 2n+1. Track its
    // one-based position in the tail following each new sieve pivot.
    long pos = ++mN;
    for (final long k : mLudic) {
      --pos;
      if (pos % k == 0) {
        return Z.valueOf(mLudic.size());
      }
      pos -= pos / k;
    }
    mLudic.add(2 * mN + 1);
    return Z.valueOf(mLudic.size());
  }
}
