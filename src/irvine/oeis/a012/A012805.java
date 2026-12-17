package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012805 arctan(sec(x)*arctan(x))=x-1/3!*x^3+33/5!*x^5-1377/7!*x^7+99649/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012805 extends EgfSequence {

  /** Construct the sequence. */
  public A012805() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sec(x)*atan(x)))")));
  }
}
