package irvine.oeis.a387;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A387475 G.f. A(x) satisfies 1 - x = Sum_{n&gt;=0} (-1)^(n mod 3) * x^n * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A387475 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A387475() {
    super((k, s) -> {
      final Series<Z> t = RING.pow(s, (k + 1) * (k + 1));
      return (k + 1) % 3 == 1 ? RING.negate(t) : t;
    });
  }
}
