package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012499 Expansion of e.g.f. tan(cos(x)*arctan(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012499 extends EgfSequence {

  /** Construct the sequence. */
  public A012499() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((cos(x)*atan(x)))")));
  }
}
