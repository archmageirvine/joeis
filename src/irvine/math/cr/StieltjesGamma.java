package irvine.math.cr;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Stieltjes constants from Euler-Maclaurin summation of the zeta function.
 * @author Gregory Morse
 */
public class StieltjesGamma extends SlowCR {

  private final int mN;
  private final Q mShift;

  /**
   * Construct the Stieltjes constant of the given index.
   * @param n nonnegative index
   */
  public StieltjesGamma(final int n) {
    this(n, Q.ONE);
  }

  /**
   * Construct a generalized Stieltjes constant for the Hurwitz zeta function.
   * @param n nonnegative index
   * @param shift positive second argument of the Hurwitz zeta function
   */
  public StieltjesGamma(final int n, final Q shift) {
    if (n < 0 || shift.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    mN = n;
    mShift = shift;
  }

  @Override
  protected Z approximate(final int precision) {
    final Z fact = Functions.FACTORIAL.z(mN);
    // On |s-1|=1/2 the remainder at cutoff t >= m after m corrections is at most
    // 8 sqrt(m) (2m)! / (2 pi m)^(2m). Cauchy's estimate costs n! 2^n.
    final int target = Math.max(32, -precision) + mN + fact.bitLength();
    // Stirling bounds the remainder above by 32 m / (pi e)^(2m) < 32 m / 2^(6m).
    final int m = (target + 16 + Z.valueOf(target).bitLength()) / 5;
    final int bits = Math.max(32, -precision) + Z.valueOf(m).bitLength() + 6;
    final Q t = mShift.add(m);
    final CR log = CR.valueOf(t).log();
    Z sum = log.pow(mN).multiply(CR.HALF.divide(CR.valueOf(t)).subtract(log.divide(mN + 1))).getApprox(-bits);
    for (int k = 0; k < m; ++k) {
      final Q x = mShift.add(k);
      if (mN == 0) {
        sum = sum.add(x.den().shiftLeft(bits).divide(x.num()));
      } else {
        final CR term = CR.valueOf(x);
        sum = sum.add(term.log().pow(mN).divide(term).getApprox(-bits));
      }
    }
    // n! times the coefficients of t^x Product_{k=1..j} (k-x).
    // Initial rounding errors grow by at most (j+1)!, canceled by the
    // factorial in each Bernoulli correction.
    final Z[] v = new Z[mN + 1];
    for (int i = 0; i <= mN; ++i) {
      v[i] = log.pow(i).multiply(fact.divide(Functions.FACTORIAL.z(i))).getApprox(-bits);
    }
    Z denom = t.num();
    Z power = t.den();
    for (int j = 1; j < 2 * m; ++j) {
      for (int i = mN; i > 0; --i) {
        v[i] = v[i].multiply(j).subtract(v[i - 1]);
      }
      v[0] = v[0].multiply(j);
      denom = denom.multiply(j + 1).multiply(t.num());
      power = power.multiply(t.den());
      if ((j & 1) != 0) {
        final Q b = Functions.BERNOULLI.q(j + 1);
        sum = sum.add(v[mN].multiply(power).multiply(b.num()).divide(denom.multiply(b.den())));
      }
    }
    return scale(sum, -bits - precision);
  }
}
