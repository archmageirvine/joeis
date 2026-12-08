package irvine.oeis.a401;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a000.A000108;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A401693 Number of ways to cut a nonempty Dyck word into a prefix and a suffix with both lengths at most n and of the same parity as n.
 * at most n and of the same parity as n.
 * @author Gregory Morse
 */
public class A401693 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> c = Series.create(new A000108());
    final Series<Q> minus = SQ.subtract(SQ.one(), SQ.x());
    final Series<Q> plus = SQ.add(SQ.one(), SQ.x());
    // Rewrite the two radicals using sqrt(1-4*x) = 1-2*x*C(x).
    final Series<Q> numerator = SQ.subtract(SQ.subtract(SQ.multiply(plus, c),
      SQ.multiply(SQ.monomial(Q.TWO, 1), SQ.substitute(c, 2))), minus);
    return SQ.divide(numerator, SQ.multiply(SQ.square(minus), plus));
  }

  /** Construct the sequence. */
  public A401693() {
    super(1, gf());
  }
}
