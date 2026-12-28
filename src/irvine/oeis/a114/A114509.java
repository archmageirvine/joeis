package irvine.oeis.a114;

import irvine.math.q.Q;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A114509 Number of Dyck paths of semilength n having no ascents of length 4.
 * @author Sean A. Irvine
 */
public class A114509 extends GfSequence {

  private static final ProxySeries<Q> SERIES = Series.createProxy();

  /** Construct the sequence. */
  public A114509() {
    super(0, SERIES);
    SERIES.set(SQ.add(SQ.one(), SQ.shift(SQ.square(SERIES), 1), SQ.negate(SQ.shift(SQ.powUnsafe(SERIES, 4), 4)), SQ.shift(SQ.powUnsafe(SERIES, 5), 5)));
  }
}
