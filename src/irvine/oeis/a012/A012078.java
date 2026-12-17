package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012078 arctan(arcsin(tan(x)))=x+1/3!*x^3+9/5!*x^5+393/7!*x^7+33009/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012078 extends EgfSequence {

  /** Construct the sequence. */
  public A012078() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(asin(tan(x)))")));
  }
}
