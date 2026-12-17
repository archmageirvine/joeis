package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012223 arcsin(arctan(tanh(x)))=x-3/3!*x^3+49/5!*x^5-2139/7!*x^7+181921/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012223 extends EgfSequence {

  /** Construct the sequence. */
  public A012223() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(atan(tanh(x)))")));
  }
}
