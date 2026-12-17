package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012081 arcsinh(arcsin(tan(x)))=x+2/3!*x^3+24/5!*x^5+888/7!*x^7+68352/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012081 extends EgfSequence {

  /** Construct the sequence. */
  public A012081() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(asin(tan(x)))")));
  }
}
