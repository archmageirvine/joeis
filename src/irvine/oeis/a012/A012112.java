package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012112 arcsin(arcsin(arcsinh(x)))=x+1/3!*x^3+17/5!*x^5+337/7!*x^7+26081/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012112 extends EgfSequence {

  /** Construct the sequence. */
  public A012112() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(asin(asinh(x)))")));
  }
}
