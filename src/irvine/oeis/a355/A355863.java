package irvine.oeis.a355;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A355863 G.f. A(x) satisfies: 0 = Sum_{n=-oo..+oo} x^(n^2) * (x^n - A(x))^(n+1).
 * @author Gregory Morse
 */
public class A355863 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param alternating negate A at odd indices
   */
  protected A355863(final boolean alternating) {
    super((k, s) -> {
      final Series<Z> a = alternating && (k & 1) != 0 ? RING.negate(s) : s;
      final Series<Z> pos = RING.pow(RING.subtract(RING.monomial(k), a), k + 1);
      final Series<Z> neg = RING.pow(RING.subtract(RING.one(), RING.shift(a, k)), 1 - k);
      final long shift = k * (k - 1);
      return RING.add(RING.shift(pos, shift), RING.shift(neg, 2 * shift));
    });
  }

  /** Construct the sequence. */
  public A355863() {
    this(false);
  }
}
