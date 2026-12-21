package irvine.oeis.a301;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A301435 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 3*x*A(x) )^n / 2^(n+1).
 * @author Gregory Morse
 */
public class A301435 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mK;
  private final Polynomial<Z> mScaled = RING.empty();

  protected A301435(final int k) {
    mK = k;
    mScaled.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A301435() {
    this(1);
  }

  @Override
  public Z next() {
    final int n = mScaled.size();
    // With the new coefficient omitted, [x^n] ((1+x)^j - (2k+1)xA(x))^j
    // is a polynomial in j of degree at most 2n.
    final Z[] diff = new Z[2 * n + 1];
    final Polynomial<Z> base = RING.onePlusXToTheN(1);
    for (int j = 0; j < diff.length; ++j) {
      diff[j] = RING.pow(RING.subtract(RING.pow(base, j, n), mScaled), j, n).coeff(n);
    }
    // Under the geometric weights, the mean of binomial(j,r) is k^r.
    Z sum = Z.ZERO;
    Z weight = Z.ONE;
    for (int r = 0; r < diff.length; ++r) {
      sum = sum.add(weight.multiply(diff[0]));
      weight = weight.multiply(mK);
      for (int j = 1; j < diff.length - r; ++j) {
        diff[j - 1] = diff[j].subtract(diff[j - 1]);
      }
    }
    // Restoring the omitted coefficient subtracts k times its scaled value.
    final Z scaled = sum.divide(mK);
    mScaled.add(scaled);
    return scaled.divide(2L * mK + 1);
  }
}
