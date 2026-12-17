package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012847 arcsinh(sec(x)*arctanh(x))=x+4/3!*x^3+28/5!*x^5+152/7!*x^7+6928/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012847 extends EgfSequence {

  /** Construct the sequence. */
  public A012847() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sec(x)*atanh(x)))")));
  }
}
