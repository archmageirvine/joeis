package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359369 a(1) = 1. Thereafter a(n) = Sum_{j=1..n} {b(a(j)), where b(a(j)) = b(a(n))}, and b is A000120.
 * @author Gregory Morse
 */
public class A359369 extends Sequence1 {

  private final long[] mCounts = new long[Long.SIZE];
  private long mTerm = 1;

  @Override
  public Z next() {
    final long res = mTerm;
    final int w = Long.bitCount(res);
    final long count = ++mCounts[w];
    mTerm = w * count;
    return Z.valueOf(res);
  }
}
