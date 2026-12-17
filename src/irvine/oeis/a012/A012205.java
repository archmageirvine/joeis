package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012205 arctan(arctan(arctan(x)))=x-6/3!*x^3+192/5!*x^5-14704/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012205 extends EgfSequence {

  /** Construct the sequence. */
  public A012205() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(atan(atan(x)))")));
  }
}
