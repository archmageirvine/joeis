package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012802 sin(sec(x)*arctan(x))=x+20/5!*x^5-784/7!*x^7+26256/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012802 extends EgfSequence {

  /** Construct the sequence. */
  public A012802() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sec(x)*atan(x)))")));
  }
}
