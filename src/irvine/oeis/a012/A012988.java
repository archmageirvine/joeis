package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012988 Expansion of e.g.f. arctan(arctan(x)+arcsin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012988 extends EgfSequence {

  /** Construct the sequence. */
  public A012988() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atan(x)+asin(x)))")));
  }
}
