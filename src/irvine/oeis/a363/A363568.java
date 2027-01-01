package irvine.oeis.a363;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A363568 Expansion of l.g.f. A(x) satisfying theta_4(x) = Sum_{n=-oo..+oo} x^n * (2*exp(A(x)) - x^n)^(n-1) where theta_4(x) = Sum_{n=-oo..+oo} (-1)^n * x^(n^2) is a Jacobi theta function.
 * @author Gregory Morse
 */
public class A363568 extends BilateralCoefficientSequence {

  private final List<Z> mLog = new ArrayList<>();

  /** Construct the sequence. */
  public A363568() {
    setOffset(1);
    super.next();
  }

  @Override
  protected Z solve(final int n) {
    // B = exp(A). Isolate the k = 0 term 1/(2B-1).
    Z sum = Z.ZERO;
    for (int k = -n; k <= n; ++k) {
      if (k != 0) {
        sum = sum.add(term(n - k, k, 2, -1, k, -1, k - 1).multiply2())
          .subtract(term(n - k, k - 1, 2, -1, k, -1, k - 1));
      }
    }
    for (int j = 1; j * j <= n; ++j) {
      final int d = n - j * j;
      sum = sum.signedAdd((j & 1) != 0, power(d, 1).multiply2().subtract(d == 0 ? 1 : 0).multiply2());
    }
    return sum.divide2();
  }

  @Override
  public Z next() {
    final int n = mLog.size() + 1;
    Z res = super.next().multiply(n);
    for (int i = 1; i < n; ++i) {
      res = res.subtract(mLog.get(i - 1).multiply(power(n - i, 1)));
    }
    mLog.add(res);
    return res;
  }
}
