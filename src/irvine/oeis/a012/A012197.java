package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012197 sinh(arctan(arcsin(x)))=x+4/5!*x^5+136/7!*x^7+1744/9!*x^9+652864/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012197 extends EgfSequence {

  /** Construct the sequence. */
  public A012197() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(atan(asin(x)))")));
  }
}
