package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012769 tan(cosh(x)*arctan(x))=x+3/3!*x^3+45/5!*x^5+1071/7!*x^7+69177/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012769 extends EgfSequence {

  /** Construct the sequence. */
  public A012769() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((cosh(x)*atan(x)))")));
  }
}
