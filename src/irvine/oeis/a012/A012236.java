package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012236 tanh(arctan(arctanh(x)))=x-2/3!*x^3+24/5!*x^5-496/7!*x^7+24192/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012236 extends EgfSequence {

  /** Construct the sequence. */
  public A012236() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(atan(atanh(x)))")));
  }
}
