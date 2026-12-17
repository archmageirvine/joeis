package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013003 arcsinh(arctan(x)+tan(x))=2*x-8/3!*x^3+328/5!*x^5-32608/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013003 extends EgfSequence {

  /** Construct the sequence. */
  public A013003() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((atan(x)+tan(x)))")));
  }
}
