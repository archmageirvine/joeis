package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A058475 Total number of interior nodes in all series-parallel networks with n labeled edges, multiple edges not allowed.
 * @author Sean A. Irvine
 */
public class A058475 extends EgfSequence {

  private static Series<Q> gf() {
    final Series<Q> v = Series.createEgf((Sequence) new A058381());
    final Series<Q> a = new A058379().s();
    return SQ.divide(SQ.subtract(SQ.multiply(a, v), new A058380().s()), SQ.subtract(SQ.one(), v));
  }

  /** Construct the sequence. */
  public A058475() {
    super(0, gf());
  }
}
