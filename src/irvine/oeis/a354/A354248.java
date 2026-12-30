package irvine.oeis.a354;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A354248 G.f. A(x) satisfies: 1 = Sum_{n=-oo..+oo} (-x)^(n^2) * A(x)^((n-1)^2).
 * @author Gregory Morse
 */
public class A354248 extends ImplicitOrdinarySum {

  private Z mCorrection;

  /**
   * Construct the series.
   * @param constant right hand side
   */
  protected A354248(final int constant) {
    super((k, s) -> {
      final Series<Z> a = RING.add(s, RING.monomial(Z.valueOf(constant - 1), 0));
      final Series<Z> pair = RING.add(RING.pow(a, (k - 1) * (k - 1)), RING.pow(a, (k + 1) * (k + 1)));
      return RING.shift((k & 1) == 0 ? RING.negate(pair) : pair, k * (k - 1));
    });
    mCorrection = Z.valueOf(constant - 1);
  }

  /** Construct the sequence. */
  public A354248() {
    this(1);
  }

  @Override
  public Z next() {
    final Z term = super.next().add(mCorrection);
    mCorrection = Z.ZERO;
    return term;
  }
}
