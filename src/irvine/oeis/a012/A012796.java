package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012796 arctan(sec(x)*tan(x))=x+3/3!*x^3-15/5!*x^5-1197/7!*x^7-255/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012796 extends EgfSequence {

  /** Construct the sequence. */
  public A012796() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sec(x)*tan(x)))")));
  }
}
