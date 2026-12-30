package irvine.oeis.a248;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.a162.A162286;

/**
 * A248876 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..3*n} T(n,k)^2 * x^k] / A(x)^n * x^n/n ) where T(n,k) equals the coefficient of x^k in (1+x+x^2+x^3)^n.
 * @author Gregory Morse
 */
public class A248876 extends A162286 {

  /**
   * Construct the series.
   * @param binomial use (1+x)^3 instead of 1+x+x^2+x^3
   */
  protected A248876(final boolean binomial) {
    super((n, s) -> {
      final Series<Z> base = binomial ? RING.pow(RING.onePlusXToTheN(1), 3) : Series.create(1, 1, 1, 1);
      final Series<Z> p = RING.pow(base, n);
      return RING.divide(RING.hadamardMultiply(p, p), RING.pow(s, n));
    });
  }

  /** Construct the sequence. */
  public A248876() {
    this(false);
  }
}
