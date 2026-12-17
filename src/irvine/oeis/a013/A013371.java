package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013371 Expansion of tan(sinh(x)-sin(x)) = 2/3!*x^3 + 2/7!*x^7 + 4480/9!*x^9 + 2/11!*x^11 + ...
 * @author Sean A. Irvine
 */
public class A013371 extends EgfSequence {

  /** Construct the sequence. */
  public A013371() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sinh(x)-sin(x)))")));
  }
}
