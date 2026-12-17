package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012974 sin(arctan(x)+sin(x))=2*x-11/3!*x^3+177/5!*x^5-5889/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012974 extends EgfSequence {

  /** Construct the sequence. */
  public A012974() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((atan(x)+sin(x)))")));
  }
}
