package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012498 arcsin(cos(x)*arctan(x))=x-4/3!*x^3+8/5!*x^5+128/7!*x^7+25216/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012498 extends EgfSequence {

  /** Construct the sequence. */
  public A012498() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((cos(x)*atan(x)))")));
  }
}
