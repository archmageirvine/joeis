package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A137496 Irregular triangle read by rows: coefficients of Laplace transform of a Bernoulli expansion: LaplaceTransform[t*Exp[x*t]/(Exp[t] - 1), t, 1/t] = Zeta[2,1+1/t-x]-&gt;shifted to Zeta[4,1+1/t-x].
 * @author Gregory Morse
 */
public class A137496 extends Sequence1 {

  private final int mOrder;
  private int mN = -1;
  private int mK = 0;
  private Z mFactor;

  protected A137496(final int order) {
    mOrder = order;
  }

  /** Construct the sequence. */
  public A137496() {
    this(4);
  }

  @Override
  public Z next() {
    if (mK > mN - mOrder + 1) {
      if (++mN < mOrder - 1) {
        return Z.ZERO;
      }
      mK = 0;
      // n! [t^n] zeta(s, 1 + 1/t - x) = (n-1)! binomial(n,s-1) B_{n-s+1}(x).
      mFactor = Functions.FACTORIAL.z(mN - 1).multiply(Binomial.binomial(mN, mOrder - 1));
    }
    return BernoulliCoefficient.coefficient(mN - mOrder + 1, mK++).multiply(mFactor).toZ();
  }
}
