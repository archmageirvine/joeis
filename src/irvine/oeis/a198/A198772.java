package irvine.oeis.a198;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A198772 Numbers having exactly one representation by the quadratic form x^2 + xy + y^2 with 0 &lt;= x &lt;= y.
 * @author Gregory Morse
 */
public class A198772 extends Sequence1 {

  private static final int BLOCK = 1 << 14;
  // A002324: the difference of the counts of divisors congruent to 1 and 2 modulo 3.
  private final SegmentedMultiplicativeSieve mSieve = new SegmentedMultiplicativeSieve(BLOCK, (p, e) -> p % 3 == 1 ? e + 1 : p % 3 == 2 && (e & 1) != 0 ? 0 : 1);
  private final int mCount;
  private long mN;

  protected A198772(final int count) {
    mCount = count;
    mN = count == 1 ? -1 : 0;
  }

  /** Construct the sequence. */
  public A198772() {
    this(1);
  }

  @Override
  public Z next() {
    if (mN < 0) {
      mN = 0;
      return Z.ZERO;
    }
    while (true) {
      final int k = (int) (mN++ % BLOCK);
      if (k == 0) {
        mSieve.sieve(mN, 1);
      }
      // A088534: identify (x,y) with (y,x), rounding up for an unpaired boundary point.
      if ((mSieve.value(k) + 1) / 2 == mCount) {
        return Z.valueOf(mN);
      }
    }
  }
}
