package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A058388 Total number of interior nodes in all essentially parallel series-parallel networks with n labeled edges, multiple edges not allowed.
 * @author Sean A. Irvine
 */
public class A058388 extends EgfSequence {

  private static Series<Q> gf() {
    final Series<Q> v = Series.createEgf((Sequence) new A058381());
    return SQ.subtract(SQ.divide(SQ.add(new A058475().s(), v), SQ.add(SQ.one(), v)), new A058379().s());
  }

  /** Construct the sequence. */
  public A058388() {
    super(0, gf());
  }
}
