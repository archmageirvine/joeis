package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012126 arctan(arcsin(tanh(x)))=x-3/3!*x^3+49/5!*x^5-1971/7!*x^7+147457/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012126 extends EgfSequence {

  /** Construct the sequence. */
  public A012126() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(asin(tanh(x)))")));
  }
}
