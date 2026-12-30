package irvine.oeis.a392;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A392468 G.f. A(x) satisfies: A(x) = 1 + x * A(x/(1 - 2*x)^2) / (1 - 2*x).
 * @author Gregory Morse
 */
public class A392468 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param scale coefficient in the outer denominator
   * @param power exponent of the outer denominator
   */
  protected A392468(final int scale, final int power) {
    super((k, s) -> {
      final Series<Z> denominator = RING.multiply(RING.pow(RING.oneMinusXToTheN(Z.TWO, 1), 2 * (k - 1)),
        RING.pow(RING.oneMinusXToTheN(Z.valueOf(scale), 1), power));
      return RING.multiply(RING.inverse(denominator), s.coeff(k - 1));
    });
  }

  /** Construct the sequence. */
  public A392468() {
    this(2, 1);
  }
}
