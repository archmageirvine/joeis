package irvine.oeis.a002;

import java.util.function.LongFunction;

import irvine.math.z.Z;
import irvine.oeis.a000.A000203;

/**
 * A002748 Sum of logarithmic numbers.
 * @author Sean A. Irvine
 */
public class A002748 extends A000203 {

  /** Construct the sequence. */
  public A002748() {
    super(0);
  }

  // n! [x^n] exp(+/-x) sum_{k>=0} f(k+1) x^k, evaluated by Horner's rule.
  static Z coefficient(final long n, final LongFunction<Z> f, final boolean alternating) {
    Z sum = f.apply(n + 1);
    for (long j = 1; j <= n; ++j) {
      final Z t = f.apply(n + 1 - j);
      sum = sum.multiply(j).add(alternating && (j & 1) != 0 ? t.negate() : t);
    }
    return sum;
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    return coefficient(n, super::a, true);
  }

  @Override
  public Z next() {
    return a(mN++);
  }
}
