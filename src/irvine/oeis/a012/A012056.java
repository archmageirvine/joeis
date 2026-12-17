package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012056 sinh(sin(arctanh(x)))=x+2/3!*x^3+16/5!*x^5+216/7!*x^7-1280/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012056 extends EgfSequence {

  /** Construct the sequence. */
  public A012056() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(sin(atanh(x)))")));
  }
}
