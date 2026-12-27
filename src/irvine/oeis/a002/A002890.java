package irvine.oeis.a002;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002890 Low temperature series for spin-1/2 Ising partition function on 2D square lattice.
 * @author Sean A. Irvine
 */
public class A002890 extends Sequence0 {

  // Some documentation on the approach taken here is in a002890.tex

  // Put x = y^2. The mean of (cos u + cos v)^(2k) is C(2k,k)^2/4^k.
  // Hence log F = log(1+x) - Sum_{k>=1} C(2k,k)^2/(4k)
  //   * (x(1-x)^2/(1+x)^4)^k.
  private final List<Z> mValues = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mWeight = new ArrayList<>();
  private final List<Z> mPrev = new ArrayList<>();
  private final List<Z> mCurr = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mValues.size();
    if (n == 0) {
      mValues.add(Z.ONE);
      return Z.ONE;
    }
    mWeight.add(Binomial.binomial(2L * n, n).divide2().square());
    mPrev.add(Z.ZERO);
    mCurr.add(Z.ONE);
    Z log = (n & 1) == 1 ? Z.ONE : Z.NEG_ONE;
    for (int k = 1; k <= n; ++k) {
      final int j = k - 1;
      final int m = n - k;
      // Coefficients of D = (1-x)^(2k)/(1+x)^(4k) from
      // (1-x^2) D' = (2kx-6k) D.
      if (m > 0) {
        final Z d = mPrev.get(j).multiply(2L * k + m - 2).subtract(mCurr.get(j).multiply(6L * k)).divide(m);
        mPrev.set(j, mCurr.get(j));
        mCurr.set(j, d);
      }
      log = log.subtract(mCurr.get(j).multiply(n).divide(k).multiply(mWeight.get(j)));
    }
    mLog.add(log);
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mLog.get(k - 1).multiply(mValues.get(n - k)));
    }
    final Z result = sum.divide(n);
    mValues.add(result);
    return result;
  }
}
