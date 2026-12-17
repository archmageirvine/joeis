package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012196 arctan(arctan(arcsin(x)))=x-3/3!*x^3+57/5!*x^5-2419/7!*x^7+198801/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012196 extends EgfSequence {

  /** Construct the sequence. */
  public A012196() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(atan(asin(x)))")));
  }
}
