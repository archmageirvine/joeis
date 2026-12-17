package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012161 arcsin(tan(arcsinh(x)))=x+2/3!*x^3+24/5!*x^5+720/7!*x^7+48000/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012161 extends EgfSequence {

  /** Construct the sequence. */
  public A012161() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(tan(asinh(x)))")));
  }
}
