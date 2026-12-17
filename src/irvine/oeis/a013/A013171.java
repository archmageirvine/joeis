package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013171 sin(arctanh(x)+arcsin(x))=2*x-5/3!*x^3-55/5!*x^5-1535/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013171 extends EgfSequence {

  /** Construct the sequence. */
  public A013171() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((atanh(x)+asin(x)))")));
  }
}
