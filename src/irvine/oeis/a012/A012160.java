package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012160 sin(tan(arcsinh(x)))=x-4/5!*x^5-136/7!*x^7+272/9!*x^9-222016/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012160 extends EgfSequence {

  /** Construct the sequence. */
  public A012160() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tan(asinh(x)))")));
  }
}
