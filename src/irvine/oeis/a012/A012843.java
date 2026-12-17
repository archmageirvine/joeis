package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012843 tan(sec(x)*arctanh(x))=x+7/3!*x^3+185/5!*x^5+11471/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012843 extends EgfSequence {

  /** Construct the sequence. */
  public A012843() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sec(x)*atanh(x)))")));
  }
}
