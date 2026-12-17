package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012140 arcsinh(arcsin(arctanh(x)))=x+2/3!*x^3+32/5!*x^5+1336/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012140 extends EgfSequence {

  /** Construct the sequence. */
  public A012140() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(asin(atanh(x)))")));
  }
}
