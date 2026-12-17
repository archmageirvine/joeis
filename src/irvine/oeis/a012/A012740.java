package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012740 arcsin(arctanh(x)*cos(x))=x+8/5!*x^5+448/7!*x^7+32384/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012740 extends EgfSequence {

  /** Construct the sequence. */
  public A012740() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((atanh(x)*cos(x)))")));
  }
}
