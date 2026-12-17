package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012937 Expansion of e.g.f. sin(tan(x)+sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012937 extends EgfSequence {

  /** Construct the sequence. */
  public A012937() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tan(x)+sin(x)))")));
  }
}
