package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012039 sinh(sin(arcsinh(x))) = x-1/3!*x^3+1/5!*x^5+111/7!*x^7-9407/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012039 extends EgfSequence {

  /** Construct the sequence. */
  public A012039() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(sin(asinh(x)))")));
  }
}
