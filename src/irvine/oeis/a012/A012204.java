package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012204 arcsin(arctan(arctan(x)))=x-3/3!*x^3+57/5!*x^5-2755/7!*x^7+251601/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012204 extends EgfSequence {

  /** Construct the sequence. */
  public A012204() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(atan(atan(x)))")));
  }
}
