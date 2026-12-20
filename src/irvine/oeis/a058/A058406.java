package irvine.oeis.a058;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A058406 Total number of interior nodes in all series-parallel networks with n labeled edges, multiple edges not allowed.
 * @author Sean A. Irvine
 */
public class A058406 extends EgfSequence {

  /** Construct the sequence. */
  public A058406() {
    super(0, SQ.divide(new A058475().s(), SQ.add(SQ.one(), Series.createEgf((Sequence) new A058381()))));
  }
}
