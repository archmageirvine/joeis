package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012092 sinh(arcsin(arctan(x)))=x+4/5!*x^5-32/7!*x^7+1936/9!*x^9-67328/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012092 extends EgfSequence {

  /** Construct the sequence. */
  public A012092() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(asin(atan(x)))")));
  }
}
