package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012949 Expansion of e.g.f. sin(tan(x)+arcsin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012949 extends EgfSequence {

  /** Construct the sequence. */
  public A012949() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tan(x)+asin(x)))")));
  }
}
