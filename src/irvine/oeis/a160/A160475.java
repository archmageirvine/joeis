package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A160475 First left hand column of the Zeta triangle A160474.
 * @author Gregory Morse
 */
public class A160475 extends Sequence2 {

  private final A160476 mColumn = new A160476();
  private final A160479 mZL = new A160479();
  private final boolean mLambda;
  private Z[] mCoeffs = {Z.ONE};
  private Z mA = Z.ZERO;

  /**
   * Construct the sequence.
   * @param lambda use the odd squares for the Lambda triangle
   */
  protected A160475(final boolean lambda) {
    mLambda = lambda;
  }

  /** Construct the sequence. */
  public A160475() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mCoeffs.length;
    Q sum = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      Q term = Functions.BERNOULLI.q(2 * k).multiply(mCoeffs[n - k]).divide(2L * k);
      if (mLambda) {
        term = term.multiply(Z.ONE.shiftLeft(2 * k - 1).subtract(1));
      }
      sum = ((k + n) & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    final long b = mLambda ? 2L * n - 1 : n;
    final Q value = sum.multiply(mColumn.next()).multiply(mLambda ? 12 : -12);
    assert value.isInteger();
    mA = value.num().subtract(mA.multiply(b * b).multiply(n == 1 ? Z.ONE : mZL.next()));
    // Multiply the coefficient polynomial by 1 + b^2*x.
    final Z[] next = new Z[n + 1];
    next[0] = Z.ONE;
    for (int i = 1; i <= n; ++i) {
      next[i] = mCoeffs[i - 1].multiply(b * b).add(i < n ? mCoeffs[i] : Z.ZERO);
    }
    mCoeffs = next;
    return mA;
  }
}
