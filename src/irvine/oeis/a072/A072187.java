package irvine.oeis.a072;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000111;

/**
 * A072187 Number of up-down involutions of length n.
 * @author Gregory Morse
 */
public class A072187 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  // Stanley's umbral formula: replace t^k by the k-th Euler zigzag number in
  // exp(t*arctan(x) + t^2/4*log((1+x^2)/(1-x^2))) / (1-x^4)^(d/4),
  // where d = 0 for odd coefficients and 1 for even coefficients.
  private static final class Series {
    private Polynomial<Z> mA = RING.zero();
    private Polynomial<Z> mB = RING.zero();
    private Polynomial<Z> mC = RING.zero();
    private Polynomial<Z> mD = RING.one();

    private Polynomial<Z> step(final int n, final int d) {
      // Differentiate and clear 1-x^4, keeping factorial-scaled coefficients.
      final Polynomial<Z> p = RING.add(mD.shift(1), RING.multiply(mC.shift(2), Z.valueOf(n - 1)));
      final Z f = Z.valueOf(n - 1).multiply(n - 2);
      final Polynomial<Z> q = RING.subtract(RING.multiply(mA, f.multiply(n - 3).multiply(n - 4 + d)), RING.multiply(mB.shift(1), f));
      mA = mB;
      mB = mC;
      mC = mD;
      mD = RING.add(p, q);
      return mD;
    }
  }

  private final Series mEven = new Series();
  private final Series mOdd = new Series();
  private final A000111 mEuler = new A000111();
  private final List<Z> mE = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mE.size();
    mE.add(mEuler.next());
    if (n == 0) {
      return Z.ONE;
    }
    final Polynomial<Z> even = mEven.step(n, 1);
    final Polynomial<Z> odd = mOdd.step(n, 0);
    final Polynomial<Z> p = (n & 1) == 0 ? even : odd;
    Z sum = Z.ZERO;
    for (int k = n; k >= 0; k -= 2) {
      sum = sum.add(mE.get(k).multiply(p.coeff(k)));
    }
    return sum.divide(Functions.FACTORIAL.z(n));
  }
}
