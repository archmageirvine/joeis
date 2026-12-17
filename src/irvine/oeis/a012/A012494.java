package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012494 Expansion of e.g.f. arctan(sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012494 extends EgfSequence {

  /** Construct the sequence. */
  public A012494() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(sin(x))")));
  }
}
