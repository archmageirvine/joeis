package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012104 sinh(arcsin(sinh(x)))=x+3/3!*x^3+41/5!*x^5+1403/7!*x^7+90641/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012104 extends EgfSequence {

  /** Construct the sequence. */
  public A012104() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(asin(sinh(x)))")));
  }
}
