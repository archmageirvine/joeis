package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012080 E.g.f.: sinh(arcsin(tan(x)))=x+4/3!*x^3+76/5!*x^5+3424/7!*x^7+285136/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012080 extends EgfSequence {

  /** Construct the sequence. */
  public A012080() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(asin(tan(x)))")));
  }
}
