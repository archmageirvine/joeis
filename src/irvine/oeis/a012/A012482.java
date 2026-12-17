package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012482 arcsin(cos(x)*arcsin(x))=x-1/3!*x^3-7/5!*x^5+23/7!*x^7+8017/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012482 extends EgfSequence {

  /** Construct the sequence. */
  public A012482() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((cos(x)*asin(x)))")));
  }
}
