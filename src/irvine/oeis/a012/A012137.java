package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012137 arctan(arcsin(arctanh(x))) = x + (1/3!)*x^3 + (17/5!)*x^5 + (673/7!)*x^7 + (54305/9!)*x^9 + ...
 * @author Sean A. Irvine
 */
public class A012137 extends EgfSequence {

  /** Construct the sequence. */
  public A012137() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(asin(atanh(x)))")));
  }
}
