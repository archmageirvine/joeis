package irvine.oeis.a007;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000364;

/**
 * A007779 Coefficients of asymptotic expansion of Ramanujan false theta series.
 * @author Sean A. Irvine
 */
public class A007779 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> LINEAR = Polynomial.create(1, 1);
  private final Sequence mSource = new A000364();
  private final ArrayList<Z> mEuler = new ArrayList<>();
  private Polynomial<Z> mPrevious = RING.zero();
  private Polynomial<Z> mCurrent = RING.one();

  @Override
  public Z next() {
    // For F = exp((1+t)*atanh(x)/2), use 2*(1-x^2)*F' = (1+t)*F.
    // The polynomial is 2^n*n!* [x^n] F; replace t^k by the k-th secant number.
    final int n = mEuler.size();
    mEuler.add(mSource.next());
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(mCurrent.coeff(k).multiply(mEuler.get(k)));
    }
    final Polynomial<Z> t = RING.add(RING.multiply(mCurrent, LINEAR), RING.multiply(mPrevious, Z.valueOf(4L * n * (n - 1))));
    mPrevious = mCurrent;
    mCurrent = t;
    return sum.shiftRight(n).divide(Functions.FACTORIAL.z(n));
  }
}
