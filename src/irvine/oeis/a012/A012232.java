package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012232 arcsin(arctan(arctanh(x)))=x+1/3!*x^3+17/5!*x^5+505/7!*x^7+32321/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012232 extends EgfSequence {

  /** Construct the sequence. */
  public A012232() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(atan(atanh(x)))")));
  }
}
