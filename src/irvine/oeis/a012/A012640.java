package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012640 arcsinh(arcsinh(x)*cos(x))=x-5/3!*x^3+73/5!*x^5-3565/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012640 extends EgfSequence {

  /** Construct the sequence. */
  public A012640() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((asinh(x)*cos(x)))")));
  }
}
