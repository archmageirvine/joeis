package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012165 tanh(tan(arcsinh(x)))=x-1/3!*x^3+1/5!*x^5-57/7!*x^7+4513/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012165 extends EgfSequence {

  /** Construct the sequence. */
  public A012165() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(tan(asinh(x)))")));
  }
}
