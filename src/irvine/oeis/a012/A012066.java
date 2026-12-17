package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012066 arctan(arcsin(arcsin(x)))=x+12/5!*x^5+248/7!*x^7+21648/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012066 extends EgfSequence {

  /** Construct the sequence. */
  public A012066() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(asin(asin(x)))")));
  }
}
