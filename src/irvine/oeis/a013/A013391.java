package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013391 -arctan(sin(x)-arctanh(x))=3/3!*x^3+23/5!*x^5+721/7!*x^7+25199/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013391 extends EgfSequence {

  /** Construct the sequence. */
  public A013391() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atanh(x)-sin(x)))")));
  }
}
