package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012637 tan(arcsinh(x)*cos(x))=x-2/3!*x^3-40/5!*x^5+824/7!*x^7+34880/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012637 extends EgfSequence {

  /** Construct the sequence. */
  public A012637() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((asinh(x)*cos(x)))")));
  }
}
