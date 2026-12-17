package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009472 Expansion of sin(sin(tan(x))).
 * @author Sean A. Irvine
 */
public class A009472 extends EgfSequence {

  /** Construct the sequence. */
  public A009472() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(sin(tan(x)))")));
  }
}
