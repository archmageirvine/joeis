package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012846 sinh(sec(x)*arctanh(x))=x+6/3!*x^3+120/5!*x^5+5376/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012846 extends EgfSequence {

  /** Construct the sequence. */
  public A012846() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sec(x)*atanh(x)))")));
  }
}
