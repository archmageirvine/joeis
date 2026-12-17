package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013169 arcsin(arctanh(x)+sin(x))=2*x+9/3!*x^3+353/5!*x^5+36799/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013169 extends EgfSequence {

  /** Construct the sequence. */
  public A013169() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((atanh(x)+sin(x)))")));
  }
}
