package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009495 Expansion of sin(sinh(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009495 extends EgfSequence {

  /** Construct the sequence. */
  public A009495() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sinh(x)*cos(x)))")));
  }
}
