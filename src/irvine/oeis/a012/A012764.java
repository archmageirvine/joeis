package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012764 arcsin(cosh(x)*sin(x))=x+3/3!*x^3+25/5!*x^5+1043/7!*x^7+72465/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012764 extends EgfSequence {

  /** Construct the sequence. */
  public A012764() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((cosh(x)*sin(x)))")));
  }
}
