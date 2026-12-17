package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012234 sinh(arctan(arctanh(x)))=x+1/3!*x^3+9/5!*x^5+281/7!*x^7+13233/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012234 extends EgfSequence {

  /** Construct the sequence. */
  public A012234() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(atan(atanh(x)))")));
  }
}
