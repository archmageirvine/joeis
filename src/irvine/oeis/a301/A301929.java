package irvine.oeis.a301;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A301929 G.f. A(x) satisfies: x = Sum_{n&gt;=1} (1+x)^(n^2) * x^n / A(x)^n.
 * @author Gregory Morse
 */
public class A301929 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A301929() {
    super((k, s) -> {
      final Series<Z> t = RING.multiply(RING.pow(RING.onePlusXToTheN(1), (k + 1) * (k + 1)), RING.pow(s, -k));
      return k == 1 ? RING.add(RING.one(), t) : t;
    });
  }
}
