package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012040 arcsinh(sin(arcsinh(x)))=x-3/3!*x^3+49/5!*x^5-2075/7!*x^7+168865/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012040 extends EgfSequence {

  /** Construct the sequence. */
  public A012040() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(sin(asinh(x)))")));
  }
}
