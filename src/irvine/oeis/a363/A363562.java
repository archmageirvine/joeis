package irvine.oeis.a363;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A363562 Expansion of g.f. A(x) satisfying 1 = Sum_{n&gt;=0} x^n * A(x)^n / (1 + x^(n+1)*A(x)^2).
 * @author Gregory Morse
 */
public class A363562 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A363562() {
    super((k, s) -> {
      final Series<Z> u = RING.pow(s, 2);
      final Series<Z> t = RING.divide(RING.multiply(RING.add(RING.one(), RING.shift(u, 1)), RING.pow(s, k)), RING.add(RING.one(), RING.shift(u, k + 2)));
      return k == 1 ? RING.add(t, RING.divide(RING.multiply(u, RING.oneMinusXToTheN(1)), RING.add(RING.one(), RING.shift(u, 2)))) : t;
    });
  }
}
