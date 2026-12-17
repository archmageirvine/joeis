package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012187 arctan(arctan(sin(x)))=x-5/3!*x^3+129/5!*x^5-8133/7!*x^7+941601/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012187 extends EgfSequence {

  /** Construct the sequence. */
  public A012187() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(atan(sin(x)))")));
  }
}
