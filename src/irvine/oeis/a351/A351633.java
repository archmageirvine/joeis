package irvine.oeis.a351;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A351633 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (-x)^n * A(x)^n * (1 - (-x)^(n+1))^(n+1).
 * @author Gregory Morse
 */
public class A351633 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A351633() {
    super((k, s) -> {
      final Series<Z> u = (k & 1) == 0 ? RING.oneMinusXToTheN(k + 2) : RING.onePlusXToTheN(k + 2);
      final Series<Z> v = RING.multiply(RING.pow(s, k + 1), RING.pow(u, k + 2));
      final Series<Z> t = (k & 1) == 0 ? RING.negate(v) : v;
      return k == 2 ? RING.add(t, RING.multiply(s, RING.add(RING.one(), RING.oneMinusXToTheN(2)))) : t;
    });
  }
}
