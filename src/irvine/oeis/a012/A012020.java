package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012020 Expansion of e.g.f.: sin(sin(arctan(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012020 extends EgfSequence {

  /** Construct the sequence. */
  public A012020() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(sin(atan(x)))")));
  }
}
