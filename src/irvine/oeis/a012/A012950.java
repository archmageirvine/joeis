package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012950 a(n) = (2n+1)! * [x^(2n+1)]; expansion of arcsin(tan(x)+arcsin(x)).
 * @author Sean A. Irvine
 */
public class A012950 extends EgfSequence {

  /** Construct the sequence. */
  public A012950() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((tan(x)+asin(x)))")));
  }
}
