package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012741 tan(arctanh(x)*cos(x))=x+1/3!*x^3+5/5!*x^5+509/7!*x^7+44393/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012741 extends EgfSequence {

  /** Construct the sequence. */
  public A012741() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((atanh(x)*cos(x)))")));
  }
}
