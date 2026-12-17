package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012566 arcsin(sinh(x)*cos(x))=x-1/3!*x^3-15/5!*x^5-201/7!*x^7+1025/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012566 extends EgfSequence {

  /** Construct the sequence. */
  public A012566() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sinh(x)*cos(x)))")));
  }
}
