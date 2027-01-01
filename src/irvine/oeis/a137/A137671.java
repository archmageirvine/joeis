package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A137671 a(n+1) is the number of preceding terms having in binary representation the same number of ones as a(n), starting with a(1) = 1.
 * @author Gregory Morse
 */
public class A137671 extends Sequence1 {

  private final long[] mCounts = new long[Long.SIZE];
  private long mTerm = 1;

  @Override
  public Z next() {
    final long res = mTerm;
    mTerm = ++mCounts[Long.bitCount(res)];
    return Z.valueOf(res);
  }
}
