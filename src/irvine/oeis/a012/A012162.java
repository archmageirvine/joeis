package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012162 tan(tan(arcsinh(x)))=x+3/3!*x^3+41/5!*x^5+1187/7!*x^7+62129/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012162 extends EgfSequence {

  /** Construct the sequence. */
  public A012162() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tan(asinh(x)))")));
  }
}
