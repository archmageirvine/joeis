package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012077 tan(arcsin(tan(x))) = x+5/3!*x^3+121/5!*x^5+6845/7!*x^7+698161/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012077 extends EgfSequence {

  /** Construct the sequence. */
  public A012077() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(asin(tan(x)))")));
  }
}
