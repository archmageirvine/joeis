package irvine.oeis.a369;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A369084 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^(n*(n-1)/2) * (x^n - A(x))^n.
 * @author Gregory Morse
 */
public class A369084 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A369084() {
    super((k, s) -> {
      // Write A = x*s and divide by x. Pair indices k+1 and -k.
      final long shift = k * (k + 1) / 2;
      final Series<Z> pos = RING.pow(RING.subtract(RING.monomial(k), s), k + 1);
      final Series<Z> neg = RING.pow(RING.subtract(RING.one(), RING.shift(s, k + 1)), -k);
      return RING.add(RING.shift(pos, shift), RING.shift(neg, shift + k * (k - 1) - 1));
    });
    setOffset(1);
  }
}
