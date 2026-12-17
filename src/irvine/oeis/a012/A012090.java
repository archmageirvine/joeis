package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012090 arctan(arcsin(arctan(x))) = x - 3/3!*x^3 + 57/5!*x^5 - 2587/7!*x^7 + 217137/9!*x^9 - ...
 * @author Sean A. Irvine
 */
public class A012090 extends EgfSequence {

  /** Construct the sequence. */
  public A012090() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(asin(atan(x)))")));
  }
}
