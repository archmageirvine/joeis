package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012474 Expansion of arcsin(cos(x)*sin(x)) = x - 3/3!*x^3 - 15/5!*x^5 + 357/7!*x^7 + 22305/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012474 extends EgfSequence {

  /** Construct the sequence. */
  public A012474() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((cos(x)*sin(x)))")));
  }
}
