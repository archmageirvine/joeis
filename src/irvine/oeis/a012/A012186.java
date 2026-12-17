package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012186 arcsin(arctan(sin(x)))=x-2/3!*x^3+24/5!*x^5-888/7!*x^7+60672/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012186 extends EgfSequence {

  /** Construct the sequence. */
  public A012186() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(atan(sin(x)))")));
  }
}
