package irvine.oeis.a120;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A120602 G.f. satisfies: 31*A(x) = 30 + 125*x + A(x)^6, starting with [1,5,15].
 * @author Georg Fischer
 */
public class A120602 extends Sequence0 {

  private int mN = -1;
  private final int mFa;
  private final int mDiv;
  private final int mPow;
  private final int mX1;
  private final Polynomial<Q> mA;

  /** Construct the sequence. */
  public A120602() {
    this(31, 25, 125, 6, 1, 5, 15);
  }

  /**
   * Generic constructor with parameters. The equation is <code>fa*A(x) = x0 + x1*x + A(x)^pow</code>.
   * @param fa parameter
   * @param div divisor
   * @param x1 first x
   * @param pow power
   * @param inits initial terms
   */
  public A120602(final int fa, final int div, final int x1, final int pow, final long... inits) {
    mFa = fa;
    mDiv = div;
    mPow = pow;
    mX1 = x1;
    final Q[] values = new Q[inits.length];
    for (int i = 0; i < inits.length; ++i) {
      values[i] = new Q(inits[i]);
    }
    mA = Polynomial.create(values);
  }

  @Override
  public Z next() {
    if (++mN >= mA.size()) {
      // Miller's recurrence for B = A^pow, using B = fa*A - x0 - x1*x.
      Q sum = mN == 1 ? new Q(mX1) : Q.ZERO;
      for (int j = 1; j < mN; ++j) {
        final Q b = mA.coeff(mN - j).multiply(mFa).subtract(j == mN - 1 ? mX1 : 0);
        sum = sum.add(mA.coeff(j).multiply(b).multiply((mPow + 1L) * j - mN));
      }
      mA.add(sum.divide((long) mN * mDiv));
    }
    return mA.coeff(mN).num();
  }
}
