package irvine.oeis.a232;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A232433 E.g.f. satisfies: A(x,q) = exp( Integral A(x,q)*A(q*x,q) dx ).
 * @author Gregory Morse
 */
public class A232433 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mA = new ArrayList<>();
  private final List<Polynomial<Z>> mSquare = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  private Polynomial<Z> product(final int n, final boolean shift) {
    Polynomial<Z> sum = RING.zero();
    for (int k = 0; k <= n; ++k) {
      final Polynomial<Z> p = RING.multiply((shift ? mSquare : mA).get(n - k), mA.get(k));
      sum = RING.add(sum, RING.multiply(p.shift(shift ? k : 0), Binomial.binomial(n, k)));
    }
    return sum;
  }

  Polynomial<Z> row(final int n) {
    // A'(x,q) = A(x,q)^2 A(qx,q).
    while (mA.size() <= n) {
      final int j = mA.size();
      mA.add(j == 0 ? RING.one() : product(j - 1, true));
      mSquare.add(product(j, false));
    }
    return mA.get(n);
  }

  @Override
  public Z next() {
    if (mN < 0 || mK > mN * (mN - 1) / 2) {
      ++mN;
      mK = 0;
    }
    return row(mN).coeff(mK++);
  }
}
