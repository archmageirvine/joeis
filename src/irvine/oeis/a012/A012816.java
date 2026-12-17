package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012816 E.g.f. arctan(sec(x)*sinh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012816 extends EgfSequence {

  /** Construct the sequence. */
  public A012816() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sec(x)*sinh(x)))")));
  }
}
