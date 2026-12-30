package irvine.oeis.a266;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A266812 G.f. A(x) satisfies: x = Sum_{n&gt;=1} x^n * A(-n*x)^n.
 * @author Gregory Morse
 */
public class A266812 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A266812() {
    // Replace x by -x and isolate the first summand.
    super((k, s) -> {
      final Series<Z> t = RING.pow(RING.substitute(s, RING.monomial(Z.valueOf(k + 1), 1)), k + 1);
      return (k & 1) == 0 ? RING.negate(t) : t;
    });
  }
}
