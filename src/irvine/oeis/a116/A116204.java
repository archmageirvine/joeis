package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A116204 a(0) = 1; for n &gt;= 1, a(n) = the number of positive divisors of n which are coprime to a(n-1).
 * @author Gregory Morse
 */
public class A116204 extends Sequence0 {

  private final boolean mPair;
  private long mN = -1;
  private long mPrevious;
  private long mCurrent = 1;

  protected A116204(final boolean pair) {
    mPair = pair;
  }

  /** Construct the sequence. */
  public A116204() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final long target = mCurrent + (mPair ? mPrevious : 0);
    mPrevious = mCurrent;
    final Z result = Integers.SINGLETON.countdiv(mN, d -> Functions.GCD.l(d, target) == 1);
    mCurrent = result.longValueExact();
    return result;
  }
}
