package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012954 arcsinh(tan(x)+arcsin(x))=2*x-5/3!*x^3+193/5!*x^5-16543/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012954 extends EgfSequence {

  /** Construct the sequence. */
  public A012954() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((tan(x)+asin(x)))")));
  }
}
