package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012057 arcsinh(sin(arctanh(x)))=x+4/5!*x^5-80/7!*x^7-3440/9!*x^9-764800/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012057 extends EgfSequence {

  /** Construct the sequence. */
  public A012057() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(sin(atanh(x)))")));
  }
}
