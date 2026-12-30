package irvine.oeis.a366;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A366731 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * A(x)^n * (1 - x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A366731 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param parameter constant in the binomial
   * @param alternating alternate the sign of the monomial
   */
  protected A366731(final int parameter, final boolean alternating) {
    super((k, s) -> {
      // Multiply by x*A. Indices -1 and 0 give 1 - A + c*x*A.
      final Z c = Z.valueOf(parameter);
      final Z sign = alternating && (k & 1) == 0 ? Z.NEG_ONE : Z.ONE;
      final Series<Z> pos = k == 1 ? RING.multiply(s, c)
        : k == 2 && parameter == 1 && !alternating ? RING.zero()
        : RING.pow(RING.multiply(s, RING.subtract(RING.monomial(c, 0), RING.monomial(sign, k - 2))), k);
      // Index -k-1 contributes at degree k*(k+1).
      final Series<Z> neg = RING.pow(RING.multiply(s, RING.subtract(RING.one(), RING.monomial(c.multiply(sign), k + 2))), -k);
      return RING.add(pos, RING.shift((k & 1) == 0 ? neg : RING.negate(neg), k * k));
    });
  }

  /** Construct the sequence. */
  public A366731() {
    this(1, false);
  }
}
