package irvine.oeis.a358;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A358937 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (x^(2*n) - A(x))^n.
 * @author Gregory Morse
 */
public class A358937 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param d slope of the exponent of the inner monomial
   */
  protected A358937(final int d) {
    super((k, s) -> {
      // Divide by x. The terms at indices 1 and -1 give x^(2d-2) - A + 1/(1-x^2*A).
      final long h = k + 1;
      final Series<Z> pos = RING.pow(RING.subtract(RING.monomial(d * h + d - 2), s), h);
      final long e = d * k + 2;
      final Series<Z> neg = RING.pow(RING.subtract(RING.one(), RING.shift(s, e)), -h);
      final Series<Z> pair = RING.add(pos, RING.shift(neg, h * (e - 2)));
      if (k != 2) {
        return pair;
      }
      return RING.add(pair, RING.add(RING.monomial(2L * d - 4), RING.divide(s, RING.subtract(RING.one(), RING.shift(s, 2)))));
    });
  }

  /** Construct the sequence. */
  public A358937() {
    this(2);
  }
}
