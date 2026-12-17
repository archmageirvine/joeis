package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009500 Expansion of sin(tan(sin(x))).
 * @author Sean A. Irvine
 */
public class A009500 extends EgfSequence {

  /** Construct the sequence. */
  public A009500() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tan(sin(x)))")));
  }
}
