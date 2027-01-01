package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A285866 a(n) = numerator((-2)^n*Sum_{k=0..n} binomial(n,k) * Bernoulli(k, 1/2)).
 * @author Gregory Morse
 */
public class A285866 extends Sequence0 {

  private final boolean mDenominator;
  private int mN = -1;

  protected A285866(final boolean denominator) {
    mDenominator = denominator;
  }

  /** Construct the sequence. */
  public A285866() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    Q sum = Q.ZERO;
    Z lcm = Z.ONE;
    for (int k = 0; k <= mN; k += 2) {
      // 2^k B_k(1/2) = (2 - 2^k) B_k.
      final Q term = Functions.BERNOULLI.q(k).multiply(Z.TWO.subtract(Z.ONE.shiftLeft(k)))
        .multiply(Functions.BINOMIAL.z(mN, k).shiftLeft(mN - k));
      if (mDenominator) {
        lcm = lcm.lcm(term.den());
      } else {
        sum = sum.add(term);
      }
    }
    return mDenominator ? lcm : sum.num().multiply((mN & 1) == 0 ? 1 : -1);
  }
}
