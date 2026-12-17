package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009471 Expansion of sin(sin(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009471 extends EgfSequence {

  /** Construct the sequence. */
  public A009471() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(sin(sinh(x)))")));
  }
}
