package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013363 arctan(sin(x)-arctan(x))=1/3!*x^3-23/5!*x^5+719/7!*x^7-40879/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013363 extends EgfSequence {

  /** Construct the sequence. */
  public A013363() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sin(x)-atan(x)))")));
  }
}
