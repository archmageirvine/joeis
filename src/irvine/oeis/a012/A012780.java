package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012780 Expansion of e.g.f. arcsin(tan(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012780 extends EgfSequence {

  /** Construct the sequence. */
  public A012780() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(tan(x))")));
  }
}
