package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402065 Order array, U, of the array W given by w(n, k) = k*(4/e)^n, for n &gt;= 1, k &gt;= 1, infinite square array read by descending antidiagonals; see Comments.
 * @author Sean A. Irvine
 */
public class A402065 extends Sequence1 {

  private final CR mX;
  private final CR mLogX;
  private long mN = 0;
  private long mM = -1;

  protected A402065(final CR x) {
    mX = x;
    mLogX = x.log();
  }

  /** Construct the sequence. */
  public A402065() {
    this(CR.FOUR.divide(CR.E));
  }

  // u(n,k) = Sum_{m=1..n+floor(log(k)/log(x))} floor(k*x^(n-m)), where x = 4/e.
  private Z t(final long n, final long k) {
    return Integers.SINGLETON.sum(1, n + CR.valueOf(k).log().divide(mLogX).floor().longValueExact(),
      j -> mX.pow(n - j).multiply(k).floor());
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM + 1, mN - mM + 1);
  }
}
