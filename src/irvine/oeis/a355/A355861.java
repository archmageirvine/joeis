package irvine.oeis.a355;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A355861 G.f. A(x) satisfies: 0 = Sum_{n=-oo..+oo} x^(n*(n-1)/2) * (x^n - A(x))^n.
 * @author Gregory Morse
 */
public class A355861 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A355861() {
    super((k, s) -> {
      // Isolate x - A, then pair indices k+1 and -k.
      final long shift = k * (k - 1) / 2;
      final Series<Z> pos = RING.pow(RING.subtract(RING.monomial(k + 1), s), k + 1);
      final Series<Z> neg = RING.pow(RING.subtract(RING.one(), RING.shift(s, k)), -k);
      final Series<Z> pair = RING.add(RING.shift(pos, shift), RING.shift(neg, shift + k * k));
      return k == 1 ? RING.add(RING.one(), pair) : pair;
    });
  }
}
