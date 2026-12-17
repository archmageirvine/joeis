package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012481 sin(cos(x)*arcsin(x))=x-3/3!*x^3+25/5!*x^5-371/7!*x^7+11985/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012481 extends EgfSequence {

  /** Construct the sequence. */
  public A012481() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((cos(x)*asin(x)))")));
  }
}
