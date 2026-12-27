package irvine.oeis.a352;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A352853 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (-x)^n * A(x)^n * A(x*A(x)^n).
 * @author Gregory Morse
 */
public class A352853 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mA = RING.empty();
  private final int mOuter;
  private final int mInner;

  protected A352853(final int outer, final int inner) {
    mOuter = outer;
    mInner = inner;
  }

  @Override
  public Z next() {
    // The summand with index zero is A(x); all others use only earlier coefficients.
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final int d = n - k;
      final Polynomial<Z> inner = RING.pow(mA, mInner * k, d).shift(1);
      final Polynomial<Z> outer = RING.pow(mA, mOuter * k, d);
      final Z t = RING.multiply(outer, RING.substitute(mA, inner, d), d).coeff(d);
      sum = (k & 1) == 1 ? sum.add(t) : sum.subtract(t);
    }
    mA.add(sum);
    return sum;
  }

  /** Construct the sequence. */
  public A352853() {
    this(1, 1);
  }
}
