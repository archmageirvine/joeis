package irvine.oeis.a247;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A247971 Least k such that 4*k/v(2*k)^2 - Pi &lt; 1/n, where the sequence v is defined in Comments.
 * @author Gregory Morse
 */
public class A247971 extends Sequence1 {

  private final boolean mLower;
  private long mN = 0;
  private long mK = 0;
  private Q mV = Q.ONE;
  private CR mError;

  protected A247971(final boolean lower) {
    mLower = lower;
  }

  /** Construct the sequence. */
  public A247971() {
    this(false);
  }

  @Override
  public Z next() {
    final CR limit = CR.valueOf(new Q(1, ++mN));
    while (mError == null || mError.compareTo(limit) >= 0) {
      ++mK;
      // v(2j+2) / v(2j) = (2j+1)/(2j).
      final long j = mLower ? mK : mK - 1;
      if (j > 0) {
        mV = mV.multiply(2 * j + 1).divide(2 * j);
      }
      mError = CR.PI.subtract(new Q(4 * mK + (mLower ? 2 : 0)).divide(mV.square())).abs();
    }
    return Z.valueOf(mK);
  }
}
