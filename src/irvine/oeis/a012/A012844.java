package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012844 arctan(sec(x)*arctanh(x))=x+3/3!*x^3-7/5!*x^5-917/7!*x^7-7183/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012844 extends EgfSequence {

  /** Construct the sequence. */
  public A012844() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sec(x)*atanh(x)))")));
  }
}
