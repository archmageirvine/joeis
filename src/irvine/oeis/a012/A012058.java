package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012058 tanh(sin(arctanh(x)))=x-1/3!*x^3+1/5!*x^5-57/7!*x^7-3167/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012058 extends EgfSequence {

  /** Construct the sequence. */
  public A012058() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(sin(atanh(x)))")));
  }
}
