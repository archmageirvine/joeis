package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012766 sin(cosh(x)*arcsin(x))=x+3/3!*x^3-15/5!*x^5-1029/7!*x^7-46239/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012766 extends EgfSequence {

  /** Construct the sequence. */
  public A012766() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((cosh(x)*asin(x)))")));
  }
}
