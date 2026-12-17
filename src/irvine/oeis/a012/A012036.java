package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012036 tan(sin(arcsinh(x)))=x-4/5!*x^5+32/7!*x^7+80/9!*x^9-34048/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012036 extends EgfSequence {

  /** Construct the sequence. */
  public A012036() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sin(asinh(x)))")));
  }
}
