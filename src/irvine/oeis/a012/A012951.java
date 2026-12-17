package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012951 tan(tan(x)+arcsin(x))=2*x+19/3!*x^3+777/5!*x^5+68913/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012951 extends EgfSequence {

  /** Construct the sequence. */
  public A012951() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tan(x)+asin(x)))")));
  }
}
