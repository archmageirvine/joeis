package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012199 tanh(arctan(arcsin(x)))=x-3/3!*x^3+49/5!*x^5-1691/7!*x^7+108961/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012199 extends EgfSequence {

  /** Construct the sequence. */
  public A012199() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(atan(asin(x)))")));
  }
}
