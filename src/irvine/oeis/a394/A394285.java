package irvine.oeis.a394;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A394285 Number of ordered rooted trees with node weights summing to n; such that the root has weight 0, non-root nodes have positive integer weights, and only nodes of even weight can have branches.
 * non-root nodes have positive integer weights, and only nodes of even weight can have branches.
 * @author Gregory Morse
 */
public class A394285 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> x2 = SQ.monomial(2);
    final Series<Q> d = SQ.subtract(SQ.one(), x2);
    final Series<Q> u = SQ.subtract(SQ.one(), SQ.divide(SQ.x(), d));
    final Series<Q> root = SQ.sqrt(SQ.subtract(SQ.square(u), SQ.divide(SQ.multiply(x2, Q.FOUR), d)));
    final Series<Q> numerator = SQ.subtract(SQ.subtract(d, SQ.x()), SQ.multiply(d, root));
    return SQ.divide(SQ.shift(numerator, -2), Q.TWO);
  }

  /** Construct the sequence. */
  public A394285() {
    super(0, gf());
  }
}
