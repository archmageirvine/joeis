package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012842 arcsin(sec(x)*arctanh(x))=x+6/3!*x^3+128/5!*x^5+7000/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012842 extends EgfSequence {

  /** Construct the sequence. */
  public A012842() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sec(x)*atanh(x)))")));
  }
}
