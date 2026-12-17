package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012233 arctan(arctan(arctanh(x)))=x-2/3!*x^3+32/5!*x^5-944/7!*x^7+64640/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012233 extends EgfSequence {

  /** Construct the sequence. */
  public A012233() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(atan(atanh(x)))")));
  }
}
