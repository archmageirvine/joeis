package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012014 arctan(sin(tan(x)))=x-1/3!*x^3+1/5!*x^5-169/7!*x^7-1823/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012014 extends EgfSequence {

  /** Construct the sequence. */
  public A012014() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(sin(tan(x)))")));
  }
}
