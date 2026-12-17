package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009818 Expansion of e.g.f.: tanh(tan(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009818 extends EgfSequence {

  /** Construct the sequence. */
  public A009818() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((tan(x)/cos(x)))")));
  }
}
