package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A355872 G.f. A(x) satisfies: x = Sum_{n=-oo..+oo} (-x)^(n^2) * A(x)^((n-1)^2).
 * @author Gregory Morse
 */
public class A355872 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A355872() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    // Work with B(x^4) = A(x)/(2x). Pair k and 1-k, which have the same shift.
    Z sum = Z.ZERO;
    for (int k = 1; k * (k + 1) / 2 <= n; ++k) {
      final int d = n - k * (k + 1) / 2;
      final int p = k * k;
      final int q = (k + 1) * (k + 1);
      sum = sum.signedAdd((k & 1) == 0, power(d, p).shiftLeft(p - 1).subtract(power(d, q).shiftLeft(q - 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    return super.next().multiply2();
  }
}
