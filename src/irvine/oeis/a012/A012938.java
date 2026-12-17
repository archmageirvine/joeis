package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012938 arcsin(tan(x)+sin(x))=2*x+9/3!*x^3+345/5!*x^5+35679/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012938 extends EgfSequence {

  /** Construct the sequence. */
  public A012938() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((tan(x)+sin(x)))")));
  }
}
