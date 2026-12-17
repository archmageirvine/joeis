package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012786 arctan(sec(x)*arcsin(x))=x+2/3!*x^3-12/5!*x^5-432/7!*x^7+10000/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012786 extends EgfSequence {

  /** Construct the sequence. */
  public A012786() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sec(x)*asin(x)))")));
  }
}
