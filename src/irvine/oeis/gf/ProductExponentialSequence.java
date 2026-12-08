package irvine.oeis.gf;

import irvine.factor.factor.Jaguar;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000009;
import irvine.oeis.a000.A000041;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Implicit exponential series with products of factors 1 +/- x^(k*j)*B(x^s)^p
 * in the exponent, with (s,p) = (j,k) or (k,j).
 * @author Gregory Morse
 */
public class ProductExponentialSequence extends NonlinearExponentialSequence {

  /** Extra multiplier of the product. */
  protected enum Prefactor {
    /** No extra multiplier. */
    NONE,
    /** B(x)^k. */
    POWER,
    /** B(x^k). */
    DILATION
  }

  /**
   * Construct the exponential sequence.
   * @param reciprocal use reciprocal factors with the minus sign
   * @param swap use (k,j) rather than (j,k)
   * @param prefactor the multiplier of the product
   */
  protected ProductExponentialSequence(final boolean reciprocal, final boolean swap, final Prefactor prefactor) {
    super(0, (k, b) -> kernel(k, b, reciprocal, swap, prefactor));
  }

  private static Series<Z> dilatedProduct(final long k, final Series<Z> power, final boolean reciprocal) {
    final Series<Z> t = SZ.shift(power, k);
    final Series<Z> factor = SZ.add(SZ.one(), reciprocal ? SZ.negate(t) : t);
    final Series<Z> deriv = SZ.cache(SZ.divide(SZ.shift(SZ.diff(factor), 1), factor));
    final LogDerivativeTransform product = new LogDerivativeTransform(new LambdaSequence(1, n -> {
      Z total = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        total = total.add(deriv.coeff(n / d.longValueExact()).multiply(d));
      }
      return reciprocal ? total.negate() : total;
    }));
    return new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return product.a(n);
      }
    };
  }

  private static Series<Z> kernel(final long k, final Series<Z> b, final boolean reciprocal, final boolean swap,
                                 final Prefactor prefactor) {
    final Series<Z> p;
    if (swap) {
      // The product is the ordinary or distinct partition series at x^k*B(x^k).
      final DirectSequence counts = reciprocal ? new A000041() : new A000009();
      final Series<Z> partitions = new AbstractInfiniteSeries<>() {
        @Override
        public Z coeff(final long n) {
          return counts.a(n);
        }
      };
      p = SZ.substitute(compose(partitions, b), k);
    } else {
      p = dilatedProduct(k, SZ.pow(b, k), reciprocal);
    }
    switch (prefactor) {
      case POWER:
        return SZ.multiply(SZ.pow(b, k), p);
      case DILATION:
        return SZ.multiply(SZ.substitute(b, k), p);
      default:
        return p;
    }
  }
}
