package irvine.oeis.a120;

import irvine.factor.prime.AlmostPrimeCount;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A120034 Number of 3-almost primes t such that 2^n &lt; t &lt;= 2^(n+1).
 * @author Gregory Morse
 */
public class A120034 extends Sequence0 {

  private final int mK;
  private Z mBound = Z.ONE;
  private Z mPrevious = Z.ZERO;

  protected A120034(final int k) {
    mK = k;
  }

  /** Construct the sequence. */
  public A120034() {
    this(3);
  }

  @Override
  public Z next() {
    mBound = mBound.multiply2();
    final Z prev = mPrevious;
    mPrevious = AlmostPrimeCount.count(mBound, mK);
    return mPrevious.subtract(prev);
  }
}
