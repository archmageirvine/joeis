package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012986 sin(arctan(x)+arcsin(x))=2*x-9/3!*x^3+105/5!*x^5-4095/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012986 extends EgfSequence {

  /** Construct the sequence. */
  public A012986() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((atan(x)+asin(x)))")));
  }
}
