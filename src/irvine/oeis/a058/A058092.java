package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058092 McKay-Thompson series of class 9a for the Monster group.
 * @author Sean A. Irvine
 */
public class A058092 extends IntegerGfSequence {

  private static Series<Q> gf(final int root) {
    final Series<Q> eta = Series.create((Sequence) new A010815());
    final Series<Q> a = SQ.pow(SQ.divide(SQ.substitute(eta, 3), eta), 12);
    final Series<Q> t = SQ.add(SQ.one(), SQ.multiply(SQ.shift(a, 1), new Q(27)));
    return SQ.powE(SQ.divide(SQ.square(t), a), new Q(1, root));
  }

  protected A058092(final int root) {
    super(0, gf(root));
  }

  /** Construct the sequence. */
  public A058092() {
    this(3);
  }
}
