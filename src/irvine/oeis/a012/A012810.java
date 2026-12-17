package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012810 arctanh(sec(x)*arctan(x))=x+3/3!*x^3+73/5!*x^5+2779/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012810 extends EgfSequence {

  /** Construct the sequence. */
  public A012810() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sec(x)*atan(x)))")));
  }
}
