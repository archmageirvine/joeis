package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012179 sinh(tan(arctanh(x)))=x+5/3!*x^3+121/5!*x^5+6621/7!*x^7+636337/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012179 extends EgfSequence {

  /** Construct the sequence. */
  public A012179() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(tan(atanh(x)))")));
  }
}
